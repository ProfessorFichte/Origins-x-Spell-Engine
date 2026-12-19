package com.origins_se.power;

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

public class SpellAccessPower extends SpellGrantPower {

    public record ProvideSpell(Identifier spellId) {
        public static final SerializableDataType<ProvideSpell> DATA_TYPE = SerializableDataType.compound(
                ProvideSpell.class,
                new SerializableData()
                        .add("spell_id", SerializableDataTypes.IDENTIFIER),
                data -> new ProvideSpell(data.get("spell_id")),
                (serializableData, value) -> {
                    SerializableData.Instance instance = serializableData.new Instance();
                    instance.set("spell_id", value.spellId());
                    return instance;
                }
        );
    }

    private final ProvideSpell provideSpell;

    public SpellAccessPower(PowerType<?> type, LivingEntity entity, ProvideSpell provideSpell) {
        super(type, entity);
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

    public static PowerFactory<SpellAccessPower> createFactory() {
        return new PowerFactory<SpellAccessPower>(
                OriginsSePowerTypes.id("spell_access"),
                new SerializableData()
                        .add("provide_spell", ProvideSpell.DATA_TYPE),
                data -> (type, entity) -> new SpellAccessPower(type, entity, data.get("provide_spell"))
        ).allowCondition();
    }
}
