package com.origins_se.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.spell_engine.client.util.SpellRender;
import org.jetbrains.annotations.Nullable;

public final class SpellStackIcon {
    private static final String KEY = "origins_se:spell_icon";
    private static final int SIZE = 16;
    private static final int ITEM_Z = 150;

    private SpellStackIcon() {
    }

    public static boolean draw(DrawContext context, ItemStack stack, int x, int y, int z) {
        var texture = texture(stack);
        if (texture == null) {
            return false;
        }
        var matrices = context.getMatrices();
        matrices.push();
        matrices.translate(0, 0, ITEM_Z + z);
        RenderSystem.enableBlend();
        context.drawTexture(texture, x, y, 0, 0, SIZE, SIZE, SIZE, SIZE);
        RenderSystem.disableBlend();
        matrices.pop();
        return true;
    }

    @Nullable
    private static Identifier texture(ItemStack stack) {
        var customData = stack.get(DataComponentTypes.CUSTOM_DATA);
        if (customData == null || !customData.contains(KEY)) {
            return null;
        }
        var spellId = Identifier.tryParse(customData.copyNbt().getString(KEY));
        if (spellId == null) {
            return null;
        }
        var texture = SpellRender.iconTexture(spellId);
        return MinecraftClient.getInstance().getResourceManager().getResource(texture).isPresent() ? texture : null;
    }
}
