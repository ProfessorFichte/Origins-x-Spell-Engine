package com.origins_se.power;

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

// Grants the player a single spell
public class SpellAccessPowerType extends SpellGrantPowerType {

    public record ProvideSpell(Identifier spellId) {
        public static final SerializableDataType<ProvideSpell> DATA_TYPE = SerializableDataType.compound(
                new SerializableData()
                        .add("spell_id", SerializableDataTypes.IDENTIFIER),
                data -> new ProvideSpell(data.get("spell_id")),
                (value, serializableData) -> serializableData.instance()
                        .set("spell_id", value.spellId())
        );
    }

    public static final TypedDataObjectFactory<SpellAccessPowerType> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("provide_spell", ProvideSpell.DATA_TYPE),
            (data, condition) -> new SpellAccessPowerType(data.get("provide_spell"), condition),
            (powerType, serializableData) -> serializableData.instance()
                    .set("provide_spell", powerType.provideSpell)
    );

    public static final PowerConfiguration<SpellAccessPowerType> CONFIGURATION =
            PowerConfiguration.of(OriginsSePowerTypes.id("spell_access"), DATA_FACTORY);

    private final ProvideSpell provideSpell;

    public SpellAccessPowerType(ProvideSpell provideSpell, Optional<EntityCondition> condition) {
        super(condition);
        this.provideSpell = provideSpell;
    }

    public Identifier spellId() {
        return provideSpell.spellId();
    }

    @Override
    public String grantKey() {
        return "origins_se:spell_access/" + provideSpell.spellId();
    }

    @Override
    public SpellContainer createContainer(World world) {
        return containerOf(List.of(provideSpell.spellId().toString()));
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return OriginsSePowerTypes.SPELL_ACCESS;
    }
}
