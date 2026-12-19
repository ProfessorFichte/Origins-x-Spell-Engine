package com.origins_se.badge;

import com.origins_se.OriginsXSpellEngine;
import com.origins_se.client.badge.SpellBadgeRendering;
import io.github.apace100.apoli.power.PowerType;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import io.github.apace100.origins.badge.Badge;
import io.github.apace100.origins.badge.BadgeFactory;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.util.Identifier;

import java.util.List;

// One badge for a whole spell pool. The origin screen splits it into one badge per spell.
public record SpellPoolIconBadge(Identifier spellPool) implements Badge {
    public static final BadgeFactory FACTORY = new BadgeFactory(
            OriginsXSpellEngine.id("spell_pool_icon"),
            new SerializableData().add("spell_pool", SerializableDataTypes.IDENTIFIER),
            data -> new SpellPoolIconBadge(data.get("spell_pool"))
    );

    @Override
    public Identifier spriteId() {
        return SpellBadgeRendering.poolSprite(spellPool);
    }

    @Override
    public boolean hasTooltip() {
        return true;
    }

    @Override
    public List<TooltipComponent> getTooltipComponents(PowerType<?> powerType, int widthLimit, float time, TextRenderer textRenderer) {
        return SpellBadgeRendering.tooltip(SpellBadgeRendering.poolSpells(spellPool), widthLimit, textRenderer);
    }

    @Override
    public SerializableData.Instance toData(SerializableData.Instance instance) {
        instance.set("spell_pool", spellPool);
        return instance;
    }

    @Override
    public BadgeFactory getBadgeFactory() {
        return FACTORY;
    }
}
