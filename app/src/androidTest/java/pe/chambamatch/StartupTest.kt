package pe.chambamatch

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.runBlocking
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.*
import org.junit.Test
import org.junit.Rule
import org.junit.rules.ExternalResource
import org.junit.rules.RuleChain
import java.io.File

class StartupTest {
    private val name = org.junit.rules.TestName()
    private val compose = createAndroidComposeRule<MainActivity>()
    private lateinit var file: File
    private lateinit var preview: File
    private var dataBackup: ByteArray? = null
    private var previewBackup: ByteArray? = null
    private val fixture = object : ExternalResource() {
        override fun before() {
            file = File(InstrumentationRegistry.getInstrumentation().targetContext.filesDir, "chambamatch.json")
            preview = File(file.parentFile, file.name + ".preview")
            dataBackup = file.takeIf { it.exists() }?.readBytes()
            previewBackup = preview.takeIf { it.exists() }?.readBytes()
            preview.delete()
            val prefs = defaultFilters().put("fuentes", JSONArray(listOf("manual")))
            val profile = JSONObject().put("carrera", "Sistemas").put("cargos_objetivo", "Desarrollador Python").put("habilidades", "Python").put("inicio_completo", true).put("preferencias", prefs)
            val jobs = (1..600).map { i -> JSONObject().put("id", "startup-$i").put("titulo", "Desarrollador Python $i").put("fuente", "manual").put("ubicacion", "Lima, Peru").put("descripcion", "Requisitos:\n" + (1..20).joinToString("\n") { "Python y SQL: conocimientos para desarrollo de sistemas, área $it." }) }
            file.writeText(JSONObject().put("perfil", profile).put("ofertas", JSONArray(jobs)).put("feedback", JSONObject()).toString())
            if (name.methodName == "cachedHomeIsBoundedAndKeepsProfileWithoutReevaluatingAllJobs") runBlocking { LocalJobsRepository(file).load() }
        }
        override fun after() {
            dataBackup?.let(file::writeBytes) ?: file.delete()
            previewBackup?.let(preview::writeBytes) ?: preview.delete()
        }
    }
    @get:Rule val rules: RuleChain = RuleChain.outerRule(name).around(fixture).around(compose)
    @Test fun navigationOpensBeforeLargeCatalogFinishesRebuilding() {
        compose.waitUntil(5_000) { compose.onAllNodesWithTag("app-ready").fetchSemanticsNodes().isNotEmpty() }
        assertTrue(compose.onAllNodesWithTag("job-card").fetchSemanticsNodes().isNotEmpty())
        compose.onNodeWithText("Perfil").performClick()
        compose.onNodeWithText("Mi perfil").assertIsDisplayed()
    }
    @Test fun cachedHomeIsBoundedAndKeepsProfileWithoutReevaluatingAllJobs() = runBlocking {
        val cached = LocalJobsRepository(file).bootstrap()
        assertEquals("Sistemas", cached.getJSONObject("perfil").text("carrera"))
        assertEquals(40, cached.rows("recomendaciones").size)
        assertTrue(cached.rows("recomendaciones").all { it.text("descripcion").isBlank() })
        Unit
    }
}
