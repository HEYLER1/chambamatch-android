package pe.chambamatch

import android.app.job.JobScheduler
import android.content.Context
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.runBlocking
import org.json.JSONObject
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

@RunWith(AndroidJUnit4::class)
class AlertPlatformTest {
    @Test fun scheduleIsUniqueAndDisablingCancelsIt() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val prefs = context.getSharedPreferences("job-alerts", Context.MODE_PRIVATE)
        val backup = prefs.all.toMap()
        val scheduler = context.getSystemService(JobScheduler::class.java)
        val oldJob = scheduler.getPendingJob(7201)
        try {
            JobAlerts.configure(context, true, JSONObject().put("perfil", JSONObject()).put("recomendaciones", org.json.JSONArray()))
            JobAlerts.configure(context, true)
            assertTrue(JobAlerts.enabled(context))
            assertEquals(1, scheduler.allPendingJobs.count { it.id == 7201 })
            val scheduled = scheduler.getPendingJob(7201)!!
            assertTrue(scheduled.isPersisted)
            assertTrue(scheduled.intervalMillis >= 60 * 60 * 1000L)
            assertEquals(MatchAlertService::class.java.name, scheduled.service.className)
            JobAlerts.configure(context, false)
            assertNull(scheduler.getPendingJob(7201))
            assertFalse(JobAlerts.enabled(context))
        } finally {
            val editor = prefs.edit().clear()
            backup.forEach { (key, value) -> when(value) { is String -> editor.putString(key, value); is Boolean -> editor.putBoolean(key, value) } }
            editor.commit()
            if (oldJob != null) scheduler.schedule(oldJob) else scheduler.cancel(7201)
        }
    }
    @Test fun foregroundAndBackgroundRepositoriesCannotOverwriteEachOthersData() = runBlocking {
        val data = File(InstrumentationRegistry.getInstrumentation().targetContext.cacheDir, "alert-sharing-${System.nanoTime()}.json")
        try {
            val foreground = LocalJobsRepository(data)
            val background = LocalJobsRepository(data)
            foreground.load(); background.load()
            foreground.saveProfile(JSONObject().put("carrera", "Sistemas"), defaultFilters())
            background.importJob(JSONObject().put("titulo", "Oferta concurrente").put("descripcion", "Sistemas"), defaultFilters())
            val loaded = foreground.load()
            assertEquals("Sistemas", loaded.getJSONObject("perfil").text("carrera"))
            assertEquals(1, loaded.rows("ofertas").size)
        } finally { data.delete() }
    }
}
