package com.origins_se.client.badge;

import com.origins_se.badge.SpellIconBadge;
import com.origins_se.badge.SpellPoolIconBadge;
import io.github.apace100.origins.badge.Badge;
import io.github.apace100.origins.badge.TooltipBadge;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;
import net.minecraft.util.Identifier;
import net.spell_engine.client.gui.SpellTooltip;
import net.spell_engine.client.util.SpellRender;
import net.spell_engine.internals.SpellRegistry;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Client side of the spell badges. Everything here runs on the render thread.
public final class SpellBadgeRendering {
    private static final Identifier FALLBACK_SPRITE = new Identifier("minecraft", "textures/misc/unknown_pack.png");

    private static final Map<Identifier, Expansion> EXPANDED = new HashMap<>();

    private SpellBadgeRendering() {
    }

    public static void register() {
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> client.execute(EXPANDED::clear));
    }

    public static List<Identifier> poolSpells(Identifier spellPool) {
        return SpellRegistry.spellPool(spellPool).spellIds().stream()
                .sorted(Comparator.comparingInt(SpellBadgeRendering::tierOf))
                .toList();
    }

    private static int tierOf(Identifier spellId) {
        var spell = SpellRegistry.getSpell(spellId);
        return spell != null && spell.learn != null ? spell.learn.tier : 0;
    }

    public static List<Badge> expandPools(Identifier powerId, List<Badge> badges) {
        var cached = EXPANDED.get(powerId);
        if (cached != null && cached.source() == badges) {
            return cached.badges();
        }
        if (badges.stream().noneMatch(badge -> badge instanceof SpellPoolIconBadge)) {
            return badges;
        }
        List<Badge> expanded = new ArrayList<>();
        for (Badge badge : badges) {
            var spells = badge instanceof SpellPoolIconBadge pool ? poolSpells(pool.spellPool()) : List.<Identifier>of();
            if (spells.isEmpty()) {
                expanded.add(badge);
            } else {
                spells.forEach(spellId -> expanded.add(new SpellIconBadge(spellId)));
            }
        }
        EXPANDED.put(powerId, new Expansion(badges, expanded));
        return expanded;
    }

    private record Expansion(List<Badge> source, List<Badge> badges) {
    }

    public static Identifier spellSprite(Identifier spellId) {
        return SpellRender.iconTexture(spellId);
    }

    public static Identifier poolSprite(Identifier spellPool) {
        var spellIds = poolSpells(spellPool);
        return spellIds.isEmpty() ? FALLBACK_SPRITE : SpellRender.iconTexture(spellIds.get(0));
    }

    public static List<TooltipComponent> tooltip(List<Identifier> spellIds, int widthLimit, TextRenderer textRenderer) {
        var player = MinecraftClient.getInstance().player;
        if (player == null) {
            return List.of();
        }
        List<TooltipComponent> components = new ArrayList<>();
        for (Identifier spellId : spellIds) {
            for (Text line : SpellTooltip.spellInfo(spellId, player, ItemStack.EMPTY, true)) {
                TooltipBadge.addLines(components, line, textRenderer, widthLimit);
            }
        }
        return components;
    }

    public static MutableText resolveSpellDescription(MutableText original) {
        var player = MinecraftClient.getInstance().player;
        if (player == null || !(original.getContent() instanceof TranslatableTextContent translatable)) {
            return original;
        }
        String key = translatable.getKey();
        if (!key.startsWith("spell.") || !key.endsWith(".description")) {
            return original;
        }
        String idPart = key.substring("spell.".length(), key.length() - ".description".length());
        int dot = idPart.indexOf('.');
        Identifier spellId = dot > 0 ? Identifier.tryParse(idPart.substring(0, dot) + ":" + idPart.substring(dot + 1)) : null;
        if (spellId == null || !key.equals(SpellTooltip.spellKeyPrefix(spellId) + ".description")) {
            return original;
        }
        List<Text> lines;
        try {
            lines = SpellTooltip.spellInfo(spellId, player, ItemStack.EMPTY, true);
        } catch (RuntimeException e) {
            return original;
        }
        // The first line is the spell name, the power already shows its own.
        if (lines.size() < 2) {
            return original;
        }
        MutableText resolved = Text.empty().setStyle(original.getStyle());
        for (int i = 1; i < lines.size(); i++) {
            if (i > 1) {
                resolved.append("\n");
            }
            resolved.append(lines.get(i));
        }
        return resolved;
    }
}
