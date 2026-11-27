package pe.chambamatch

import org.json.JSONArray
import org.json.JSONObject

/** Pure policy: baseline first, then only unseen, strictly better local opportunities. */
object BetterMatchPolicy {
    data class Decision(val state: JSONObject, val offer: JSONObject?)
    fun evaluate(result: JSONObject, previous: JSONObject?, notify: Boolean): Decision {
        val profile = result.optJSONObject("perfil") ?: JSONObject()
        val prefs = profile.optJSONObject("preferencias") ?: defaultFilters()
        val region = prefs.text("ubicacion")
        val country = searchCountry(prefs)
        val identity = profile.copyJson().apply { remove("preferencias") }.toString() + "|" + searchCountry(prefs) + "|" + region + "|" + prefs.text("modalidad")
        val signature = JobParser.id(identity)
        val eligible = result.rows("recomendaciones").filter { job ->
            val knownCountry = CountryScope.confirmedCountry(job.text("pais").ifBlank { job.text("ubicacion") })
            (country.isBlank() || knownCountry == null || CountryScope.canonicalName(knownCountry) == CountryScope.canonicalName(country)) &&
            job.text("valoracion") != "no_interesa" && job.text("estado") !in listOf("vencida", "cerrada") &&
                (region.isBlank() || RecommendationEngine.contains(job.text("ubicacion"), region) || job.text("region_busqueda") == region)
        }
        val same = previous?.text("signature") == signature
        val seen = if (same) previous!!.strings("seen").toSet() else emptySet()
        fun score(job: JSONObject) = job.number("semejanza") ?: 0.0
        val best = if (same) eligible.filter { it.text("id") in seen }.maxOfOrNull(::score) ?: -1.0 else -1.0
        val candidate = if (same && notify) eligible.filter { it.text("id") !in seen && score(it) > best + .000001 }.maxByOrNull(::score) else null
        val high = maxOf(best, eligible.maxOfOrNull(::score) ?: -1.0)
        val ids = (seen + eligible.map { it.text("id") }).toList().takeLast(20_000)
        return Decision(JSONObject().put("signature", signature).put("best", high).put("seen", JSONArray(ids)), candidate)
    }
}
