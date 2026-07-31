package com.origins_se.power;

import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataType;
import io.github.apace100.calio.data.SerializableDataTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.spell_engine.api.spell.container.SpellContainer;
import net.spell_engine.internals.container.SpellContainerSource;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;

// Grants the player a single spell regardless of what they're holding
public class SpellAccessPowerType extends PowerType {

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

    private String containerKey() {
        return "origins_se:spell_access/" + provideSpell.spellId();
    }

    public Identifier spellId() {
        return provideSpell.spellId();
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return OriginsSePowerTypes.SPELL_ACCESS;
    }

    @Override
    public void onInit() {
        if (!(getHolder() instanceof PlayerEntity player)) {
            return;
        }
        var containers = ((SpellContainerSource.Owner) player).serverSideSpellContainers();
        containers.put(containerKey(), new SpellContainer(
                SpellContainer.ContentType.CONTAINED, "", "", "", 1,
                List.of(provideSpell.spellId().toString()), 0));
        SpellContainerSource.setDirtyServerSide(player);
    }

    @Override
    public void onRemoved() {
        if (!(getHolder() instanceof PlayerEntity player)) {
            return;
        }
        var containers = ((SpellContainerSource.Owner) player).serverSideSpellContainers();
        containers.remove(containerKey());
        SpellContainerSource.setDirtyServerSide(player);
    }
}
