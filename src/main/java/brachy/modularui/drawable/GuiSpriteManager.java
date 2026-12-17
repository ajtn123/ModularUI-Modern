package brachy.modularui.drawable;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.data.AtlasIds;
import net.minecraft.resources.Identifier;

import org.jetbrains.annotations.Nullable;

/**
 * Looks up ModularUI textures in the vanilla GUI atlas.
 * <p>
 * The atlas lists individual ModularUI files under their paths relative to {@code textures/gui}.
 * A directory source would also include every other mod's GUI files. Addons can declare individual
 * sprites with the same convention. GuiDraw binds unlisted textures directly on demand.
 */
public final class GuiSpriteManager {

    private GuiSpriteManager() {}

    public static TextureAtlas getAtlas() {
        return Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(AtlasIds.GUI);
    }

    /**
     * @param location the sprite id, e.g. {@code "modularui:slot/item"}
     * @return the sprite, or {@code null} if the atlas does not contain it
     */
    public static @Nullable TextureAtlasSprite getSprite(Identifier location) {
        TextureAtlasSprite sprite = getAtlas().getSprite(location);
        if (sprite.contents().name().equals(MissingTextureAtlasSprite.getLocation())) {
            return null;
        }
        return sprite;
    }
}
