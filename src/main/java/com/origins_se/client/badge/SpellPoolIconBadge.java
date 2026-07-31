package com.origins_se.client.badge;

import io.github.apace100.apoli.power.Power;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import io.github.apace100.origins.badge.Badge;
import io.github.apace100.origins.badge.BadgeFactory;
import io.github.apace100.origins.badge.TooltipBadge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.spell_engine.api.spell.registry.SpellRegistry;
import net.spell_engine.client.gui.SpellTooltip;
import net.spell_engine.client.util.SpellRender;

import java.util.ArrayList;
import java.util.List;

public record SpellPoolIconBadge(Identifier spellTag) implements Badge {
    private static final Identifier FALLBACK_SPRITE = Identifier.of("minecraft", "textures/misc/unknown_pack.png");

    public static final Identifier FACTORY_ID = Identifier.of(OriginsSeBadges.NAMESPACE, "spell_pool_icon");
    public static final BadgeFactory FACTORY = new BadgeFactory(
            FACTORY_ID,
            new SerializableData().add("spell_tag", SerializableDataTypes.IDENTIFIER),
            data -> new SpellPoolIconBadge(data.get("spell_tag"))
    );

    private List<Identifier> spellIds() {
        var world = MinecraftClient.getInstance().world;
        if (world == null) {
            return List.of();
        }
        return SpellRegistry.entries(world, spellTag).stream()
                .map(entry -> entry.getKey().orElseThrow().getValue())
                .toList();
    }

    @Override
    public Identifier spriteId() {
        var spellIds = spellIds();
        return spellIds.isEmpty() ? FALLBACK_SPRITE : SpellRender.iconTexture(spellIds.get(0));
    }

    @Override
    public boolean hasTooltip() {
        return true;
    }

    @Override
    public List<TooltipComponent> getTooltipComponents(Power power, int widthLimit, float time, TextRenderer textRenderer) {
        var player = MinecraftClient.getInstance().player;
        if (player == null) {
            return List.of();
        }
        List<TooltipComponent> components = new ArrayList<>();
        for (Identifier spellId : spellIds()) {
            for (Text line : SpellTooltip.spellEntry(spellId, player, ItemStack.EMPTY, true, 0)) {
                TooltipBadge.addLines(components, line, textRenderer, widthLimit);
            }
        }
        return components;
    }

    @Override
    public SerializableData.Instance toData(SerializableData.Instance instance) {
        instance.set("spell_tag", spellTag);
        return instance;
    }

    @Override
    public BadgeFactory getBadgeFactory() {
        return FACTORY;
    }
}
