package com.origins_se.power;

import io.github.apace100.apoli.power.Power;
import io.github.apace100.apoli.power.PowerType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import net.spell_engine.api.spell.container.SpellContainer;
import net.spell_engine.api.spell.registry.SpellRegistry;

import java.util.List;
import java.util.Optional;

public abstract class SpellGrantPower extends Power {

    protected SpellGrantPower(PowerType<?> type, LivingEntity entity) {
        super(type, entity);
    }

    public abstract String grantKey();

    public abstract SpellContainer createContainer(World world);

    protected static SpellContainer containerOf(List<String> spellIds) {
        return new SpellContainer(SpellContainer.ContentType.CONTAINED, "", "", "", spellIds.size(), spellIds, 0);
    }

    // Spell Engine's own tag lookup throws when the tag doesn't exist,
    // so a typo or a missing spell mod would crash the player tick.
    public static Optional<List<Identifier>> spellsInTag(World world, Identifier spellTag) {
        return SpellRegistry.from(world).getEntryList(TagKey.of(SpellRegistry.KEY, spellTag))
                .map(entries -> entries.stream()
                        .flatMap(entry -> entry.getKey().stream())
                        .map(key -> key.getValue())
                        .toList());
    }
}
