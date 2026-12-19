package com.origins_se.power;

import io.github.apace100.apoli.power.Power;
import io.github.apace100.apoli.power.PowerType;
import io.github.apace100.apoli.power.factory.PowerFactory;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataType;
import io.github.apace100.calio.data.SerializableDataTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;

public class SpellPoolAccessPower extends Power {

    public record ProvideSpellPool(Identifier spellPool) {
        public static final SerializableDataType<ProvideSpellPool> DATA_TYPE = SerializableDataType.compound(
                ProvideSpellPool.class,
                new SerializableData()
                        .add("spell_pool", SerializableDataTypes.IDENTIFIER),
                data -> new ProvideSpellPool(data.get("spell_pool")),
                (serializableData, value) -> {
                    SerializableData.Instance instance = serializableData.new Instance();
                    instance.set("spell_pool", value.spellPool());
                    return instance;
                }
        );
    }

    private final ProvideSpellPool provideSpellPool;

    public SpellPoolAccessPower(PowerType<?> type, LivingEntity entity, ProvideSpellPool provideSpellPool) {
        super(type, entity);
        this.provideSpellPool = provideSpellPool;
    }

    public Identifier spellPoolId() {
        return provideSpellPool.spellPool();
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
