package pe.chambamatch

import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.*
import org.junit.Test

class BetterMatchPolicyTest {
    private fun job(id: String, score: Double, location: String = "Lima, Peru") = JSONObject().put("id", id).put("semejanza", score).put("ubicacion", location).put("estado", "en plazo")
    private fun result(vararg jobs: JSONObject, region: String = "Lima") = JSONObject().put("perfil", JSONObject().put("carrera", "Sistemas").put("preferencias", defaultFilters().put("ubicacion", region))).put("recomendaciones", JSONArray(jobs.toList()))
    @Test fun firstLoadSeedsWithoutNotifyingAndNewBetterLocalOfferNotifiesOnce() {
        val old = job("old", .4)
        val baseline = BetterMatchPolicy.evaluate(result(old), null, true)
        assertNull(baseline.offer)
        val best = job("better", .8)
        val decision = BetterMatchPolicy.evaluate(result(old, best), baseline.state, true)
        assertEquals("better", decision.offer!!.text("id"))
        assertNull(BetterMatchPolicy.evaluate(result(old, best), decision.state, true).offer)
    }
    @Test fun worseEqualForeignUnknownLocationAndExpiredOffersDoNotNotify() {
        val baseline = BetterMatchPolicy.evaluate(result(job("old", .6)), null, false).state
        val expired = job("expired", 1.0).put("estado", "vencida")
        val declined = job("declined", 1.0).put("valoracion", "no_interesa")
        val decision = BetterMatchPolicy.evaluate(result(job("old", .6), job("low", .3), job("equal", .6), job("far", 1.0, "Cusco, Peru"), job("unknown", 1.0, ""), job("foreign", 1.0, "Lima, United States"), expired, declined), baseline, true)
        assertNull(decision.offer)
    }
    @Test fun locationChangeResetsBaselineAndOldOffersAreNeverRenotifiedAfterScoreChange() {
        val baseline = BetterMatchPolicy.evaluate(result(job("old", .4)), null, false).state
        assertNull(BetterMatchPolicy.evaluate(result(job("old", .9)), baseline, true).offer)
        assertNull(BetterMatchPolicy.evaluate(result(job("new", .9, "Cusco"), region = "Cusco"), baseline, true).offer)
    }
    @Test fun expiredBestDoesNotBlockFutureNotificationsForever() {
        val old = job("old", .95)
        val baseline = BetterMatchPolicy.evaluate(result(old), null, false).state
        val decision = BetterMatchPolicy.evaluate(result(old.put("estado", "vencida"), job("new", .8)), baseline, true)
        assertEquals("new", decision.offer!!.text("id"))
    }
    @Test fun onlyBestNewOfferIsSelectedAndStateSurvivesSerialization() {
        val baseline = BetterMatchPolicy.evaluate(result(), null, false).state
        val decision = BetterMatchPolicy.evaluate(result(job("a", .5), job("b", .9)), JSONObject(baseline.toString()), true)
        assertEquals("b", decision.offer!!.text("id"))
        assertNull(BetterMatchPolicy.evaluate(result(job("a", .5), job("b", .9)), JSONObject(decision.state.toString()), true).offer)
    }
}
