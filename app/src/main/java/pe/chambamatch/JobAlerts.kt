package pe.chambamatch

import android.app.*
import android.app.job.*
import android.content.*
import android.net.Uri
import kotlinx.coroutines.*
import org.json.JSONObject
import java.io.File

object JobAlerts {
    private const val JOB = 7201
    private const val CHANNEL = "better-local-matches"
    private fun prefs(context: Context) = context.getSharedPreferences("job-alerts", Context.MODE_PRIVATE)
    fun enabled(context: Context) = prefs(context).getBoolean("enabled", false)
    @Synchronized fun configure(context: Context, enabled: Boolean, initial: JSONObject? = null) {
        prefs(context).edit().putBoolean("enabled", enabled).apply()
        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(NotificationChannel(CHANNEL, "Mejores ofertas cercanas", NotificationManager.IMPORTANCE_DEFAULT))
        val scheduler = context.getSystemService(JobScheduler::class.java)
        if (!enabled) { scheduler.cancel(JOB); manager.cancel(JOB); return }
        if (initial != null) observe(context, initial, false)
        if (scheduler.getPendingJob(JOB) == null) scheduler.schedule(JobInfo.Builder(JOB, ComponentName(context, MatchAlertService::class.java))
            .setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY).setRequiresBatteryNotLow(true)
            .setPeriodic(60 * 60 * 1000L, 15 * 60 * 1000L).setPersisted(true).build())
    }
    @Synchronized fun observe(context: Context, result: JSONObject, notify: Boolean) {
        if (!enabled(context)) return
        val store = prefs(context)
        val previous = runCatching { JSONObject(store.getString("baseline", "")!!) }.getOrNull()
        val decision = BetterMatchPolicy.evaluate(result, previous, notify)
        val manager = context.getSystemService(NotificationManager::class.java)
        val job = decision.offer
        if (job != null && manager.areNotificationsEnabled()) {
            val target = Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            val url = job.text("url")
            val uri = runCatching { Uri.parse(url) }.getOrNull()
            if (uri?.scheme == "https" && !uri.host.isNullOrBlank()) { target.action = Intent.ACTION_VIEW; target.data = uri }
            val pending = PendingIntent.getActivity(context, JOB, target, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            val gaps = job.rows("requisitos").count { it.text("estado") == "brecha" }
            val region = result.optJSONObject("perfil")?.optJSONObject("preferencias")?.text("ubicacion").orEmpty()
            val text = "${job.text("titulo")} · ${job.text("empresa")}\n${job.text("ubicacion")}" + if (gaps > 0) "\n$gaps requisitos con diferencias: revisa las bases." else "\nRevisa los requisitos completos antes de postular."
            try {
                manager.notify(JOB, Notification.Builder(context, CHANNEL).setSmallIcon(pe.chambamatch.R.drawable.ic_notification)
                    .setContentTitle(if (region.isBlank()) "Una oferta encaja mejor contigo" else "Mejor coincidencia en $region")
                    .setContentText(job.text("titulo")).setStyle(Notification.BigTextStyle().bigText(text))
                    .setContentIntent(pending).setOnlyAlertOnce(true).setAutoCancel(true).build())
            } catch (_: SecurityException) { return }
        }
        store.edit().putString("baseline", decision.state.toString()).commit()
    }
}

class MatchAlertService : JobService() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var work: Job? = null
    private var active: JobParameters? = null
    override fun onStartJob(params: JobParameters): Boolean {
        active = params
        work = scope.launch {
            try {
                if (!JobAlerts.enabled(this@MatchAlertService) || !getSystemService(NotificationManager::class.java).areNotificationsEnabled()) return@launch
                WorldLocations.load(this@MatchAlertService)
                val repository = LocalJobsRepository(File(filesDir, "chambamatch.json"))
                val initial = repository.load()
                val profile = initial.optJSONObject("perfil") ?: JSONObject()
                val query = RecommendationEngine.discoveryQuery(profile)
                if (query.isBlank()) return@launch
                JobAlerts.observe(this@MatchAlertService, initial, false)
                val filters = (profile.optJSONObject("preferencias") ?: defaultFilters()).copyJson().apply {
                    put("cargo", query); put("ubicacion", ""); put("tipo", ""); put("region_seleccionada", false)
                    put("ajustar_perfil", false); put("requisitos_confirmados", false)
                }
                repository.search(filters, persistPreferences = false, onSource = { JobAlerts.observe(this@MatchAlertService, it, true) }) { }
            } catch (e: CancellationException) { throw e }
            catch (_: Exception) { /* Keep existing data and try on the next scheduled run. */ }
            finally { withContext(NonCancellable + Dispatchers.Main) { if (active === params) { active = null; jobFinished(params, false) } } }
        }
        return true
    }
    override fun onStopJob(params: JobParameters): Boolean { active = null; work?.cancel(); return JobAlerts.enabled(this) }
    override fun onDestroy() { scope.cancel(); super.onDestroy() }
}
