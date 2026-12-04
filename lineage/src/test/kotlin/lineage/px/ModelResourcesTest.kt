package lineage.px

import com.google.gson.JsonParser
import kotlin.test.Test
import kotlin.test.assertTrue
import kotlin.test.fail

class ModelResourcesTest {
    private fun load(name: String) = javaClass.classLoader.getResourceAsStream("models/$name.bbmodel")?.reader()?.use { JsonParser.parseReader(it).asJsonObject }

    @Test
    fun everyBundledModelShips() {
        LineagePlugin.BUNDLED_MODELS.forEach { assertTrue(load(it) != null, "missing models/$it.bbmodel") }
    }

    @Test
    fun standsHaveSharedAnimations() {
        LineagePlugin.BUNDLED_MODELS.filter { it.startsWith("stand_") }.forEach { name ->
            val model = load(name) ?: fail("missing $name")
            val animations = model.getAsJsonArray("animations").map { it.asJsonObject["name"].asString }.toSet()
            val missing = listOf("idle", "summon", "punch", "barrage", "time_stop") - animations
            assertTrue(missing.isEmpty(), "$name lacks $missing")
            assertTrue(model.getAsJsonArray("textures")[0].asJsonObject["source"].asString.startsWith("data:image/png"), "$name texture not embedded")
        }
    }
}
