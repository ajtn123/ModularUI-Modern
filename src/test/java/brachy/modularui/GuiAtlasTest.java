// SPDX-License-Identifier: LGPL-3.0-only
package brachy.modularui;

import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

class GuiAtlasTest {

    @Test
    void onlyRegisterModularUiFilesUnderTheirGuiPaths() throws IOException {
        Path assets = Path.of(System.getProperty("modularui.testResources"), "assets");
        var atlas = JsonParser.parseString(Files.readString(assets.resolve("minecraft/atlases/gui.json")));
        var sprites = new HashSet<String>();
        for (var entry : atlas.getAsJsonObject().getAsJsonArray("sources")) {
            var source = entry.getAsJsonObject();
            // Directory sources scan that path in every namespace, including unrelated mods and packs.
            assertEquals("minecraft:single", source.get("type").getAsString());
            var id = source.get("resource").getAsString();
            assertTrue(id.startsWith("modularui:gui/"), id);
            String path = id.substring("modularui:gui/".length());
            assertEquals("modularui:" + path, source.get("sprite").getAsString());
            assertTrue(sprites.add(path), id);
            assertTrue(Files.isRegularFile(assets.resolve("modularui/textures/gui/" + path + ".png")), id);
        }
        assertTrue(sprites.contains("slot/item"));
        assertTrue(sprites.contains("icons/animated_gradient"));
    }
}
