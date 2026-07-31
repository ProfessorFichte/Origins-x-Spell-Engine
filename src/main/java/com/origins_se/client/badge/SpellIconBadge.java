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
import net.spell_engine.client.gui.SpellTooltip;
import net.spell_engine.client.util.SpellRender;

import java.util.ArrayList;
import java.util.List;

// Shows the granted spell's icon as an Origins power badge, with Spell Engine's own tooltip on hover.
public record SpellIconBadge(Identifier spellId) implements Badge {
    public static final Identifier FACTORY_ID = Identifier.of(OriginsSeBadges.NAMESPACE, "spell_icon");
    public static final BadgeFactory FACTORY = new BadgeFactory(
            FACTORY_ID,
            new SerializableData().add("spell_id", SerializableDataTypes.IDENTIFIER),
            data -> new SpellIconBadge(data.get("spell_id"))
    );

    @Override
    public Identifier spriteId() {
        return SpellRender.iconTexture(spellId);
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
        for (Text line : SpellTooltip.spellEntry(spellId, player, ItemStack.EMPTY, true, 0)) {
            TooltipBadge.addLines(components, line, textRenderer, widthLimit);
        }
        return components;
    }

    @Override
    public SerializableData.Instance toData(SerializableData.Instance instance) {
        instance.set("spell_id", spellId);
        return instance;
    }

    @Override
    public BadgeFactory getBadgeFactory() {
        return FACTORY;
    }
}
