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
import net.spell_engine.api.spell.registry.SpellRegistry;
import net.spell_engine.internals.container.SpellContainerSource;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;

// Grants every spell in a Spell Engine spell tag (e.g. "wizards:spell_book/frost")
public class SpellPoolAccessPowerType extends PowerType {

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

    private final ProvideSpellPool provideSpellPool;

    public SpellPoolAccessPowerType(ProvideSpellPool provideSpellPool, Optional<EntityCondition> condition) {
        super(condition);
        this.provideSpellPool = provideSpellPool;
    }

    private String containerKey() {
        return "origins_se:spell_pool_access/" + provideSpellPool.spellTag();
    }

    public Identifier spellTag() {
        return provideSpellPool.spellTag();
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return OriginsSePowerTypes.SPELL_POOL_ACCESS;
    }

    @Override
    public void onInit() {
        if (!(getHolder() instanceof PlayerEntity player)) {
            return;
        }
        var spellIds = SpellRegistry.entries(player.getWorld(), provideSpellPool.spellTag()).stream()
                .map(entry -> entry.getKey().orElseThrow().getValue().toString())
                .toList();
        var containers = ((SpellContainerSource.Owner) player).serverSideSpellContainers();
        containers.put(containerKey(), new SpellContainer(
                SpellContainer.ContentType.CONTAINED, "", "", "", spellIds.size(), spellIds, 0));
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
