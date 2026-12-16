package com.origins_se.badge;

import com.origins_se.OriginsXSpellEngine;
import com.origins_se.client.badge.SpellBadgeRendering;
import io.github.apace100.apoli.power.Power;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import io.github.apace100.origins.badge.Badge;
import io.github.apace100.origins.badge.BadgeFactory;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.util.Identifier;

import java.util.List;

// Shows the granted spell's icon as an Origins power badge, with Spell Engine's own tooltip on hover.
public record SpellIconBadge(Identifier spellId) implements Badge {
    public static final BadgeFactory FACTORY = new BadgeFactory(
            OriginsXSpellEngine.id("spell_icon"),
            new SerializableData().add("spell_id", SerializableDataTypes.IDENTIFIER),
            data -> new SpellIconBadge(data.get("spell_id"))
    );

    @Override
    public Identifier spriteId() {
        return SpellBadgeRendering.spellSprite(spellId);
    }

    @Override
    public boolean hasTooltip() {
        return true;
    }

    @Override
    public List<TooltipComponent> getTooltipComponents(Power power, int widthLimit, float time, TextRenderer textRenderer) {
        return SpellBadgeRendering.tooltip(List.of(spellId), widthLimit, textRenderer);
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
