package com.origins_se.power;

import com.origins_se.OriginsXSpellEngine;
import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataType;
import io.github.apace100.calio.data.SerializableDataTypes;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import net.spell_engine.api.spell.container.SpellContainer;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

// Grants every spell in a Spell Engine spell tag (e.g. "wizards:spell_book/frost")
public class SpellPoolAccessPowerType extends SpellGrantPowerType {

    public record ProvideSpellPool(Identifier spellTag) {
        public static final SerializableDataType<ProvideSpellPool> DATA_TYPE = SerializableDataType.compound(
                new SerializableData()
                        .add("spell_tag", SerializableDataTypes.IDENTIFIER),
                data -> new ProvideSpellPool(data.get("spell_tag")),
                (value, serializableData) -> serializableData.instance()
                        .set("spell_tag", value.spellTag())
        );
    }

    public static final TypedDataObjectFactory<SpellPoolAccessPowerType> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("provide_spell_pool", ProvideSpellPool.DATA_TYPE),
            (data, condition) -> new SpellPoolAccessPowerType(data.get("provide_spell_pool"), condition),
            (powerType, serializableData) -> serializableData.instance()
                    .set("provide_spell_pool", powerType.provideSpellPool)
    );

    public static final PowerConfiguration<SpellPoolAccessPowerType> CONFIGURATION =
            PowerConfiguration.of(OriginsSePowerTypes.id("spell_pool_access"), DATA_FACTORY);

    private static final Set<Identifier> WARNED_TAGS = ConcurrentHashMap.newKeySet();

    private final ProvideSpellPool provideSpellPool;

    public SpellPoolAccessPowerType(ProvideSpellPool provideSpellPool, Optional<EntityCondition> condition) {
        super(condition);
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

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return OriginsSePowerTypes.SPELL_POOL_ACCESS;
    }
}
