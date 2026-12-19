package com.origins_se.power;

import com.origins_se.OriginsXSpellEngine;
import io.github.apace100.apoli.power.PowerType;
import io.github.apace100.apoli.power.factory.PowerFactory;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataType;
import io.github.apace100.calio.data.SerializableDataTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import net.spell_engine.api.spell.container.SpellContainer;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

// Grants every spell in a Spell Engine spell tag (e.g. "wizards:spell_book/fire")
public class SpellPoolAccessPower extends SpellGrantPower {

    public record ProvideSpellPool(Identifier spellTag) {
        public static final SerializableDataType<ProvideSpellPool> DATA_TYPE = SerializableDataType.compound(
                ProvideSpellPool.class,
                new SerializableData()
                        .add("spell_tag", SerializableDataTypes.IDENTIFIER),
                data -> new ProvideSpellPool(data.get("spell_tag")),
                (serializableData, value) -> {
                    SerializableData.Instance instance = serializableData.new Instance();
                    instance.set("spell_tag", value.spellTag());
                    return instance;
                }
        );
    }

    private static final Set<Identifier> WARNED_TAGS = ConcurrentHashMap.newKeySet();

    private final ProvideSpellPool provideSpellPool;

    public SpellPoolAccessPower(PowerType<?> type, LivingEntity entity, ProvideSpellPool provideSpellPool) {
        super(type, entity);
        this.provideSpellPool = provideSpellPool;
    }

    public Identifier spellTag() {
        return provideSpellPool.spellTag();
    }

    @Override
    public String grantKey() {
        return "origins_se:spell_pool_access/" + provideSpellPool.spellTag();
    }

    @Override
    public SpellContainer createContainer(World world) {
        var spellIds = spellsInTag(world, spellTag());
        if (spellIds.isEmpty()) {
            if (!world.isClient() && WARNED_TAGS.add(spellTag())) {
                OriginsXSpellEngine.LOGGER.warn("Spell tag {} doesn't exist, the power grants no spells", spellTag());
            }
            return containerOf(List.of());
        }
        return containerOf(spellIds.get().stream().map(Identifier::toString).toList());
    }

    public static PowerFactory<SpellPoolAccessPower> createFactory() {
        return new PowerFactory<SpellPoolAccessPower>(
                OriginsSePowerTypes.id("spell_pool_access"),
                new SerializableData()
                        .add("provide_spell_pool", ProvideSpellPool.DATA_TYPE),
                data -> (type, entity) -> new SpellPoolAccessPower(type, entity, data.get("provide_spell_pool"))
        ).allowCondition();
    }
}
