package com.origins_se.power;

import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.apoli.registry.ApoliRegistries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class OriginsSePowerTypes {
    public static final String NAMESPACE = "origins_se";

    public static final PowerConfiguration<SpellAccessPowerType> SPELL_ACCESS =
            register(SpellAccessPowerType.CONFIGURATION);
    public static final PowerConfiguration<SpellPoolAccessPowerType> SPELL_POOL_ACCESS =
            register(SpellPoolAccessPowerType.CONFIGURATION);

    public static Identifier id(String path) {
        return Identifier.of(NAMESPACE, path);
    }

    private static <T extends PowerType> PowerConfiguration<T> register(PowerConfiguration<T> config) {
        @SuppressWarnings("unchecked")
        PowerConfiguration<PowerType> casted = (PowerConfiguration<PowerType>) config;
        Registry.register(ApoliRegistries.POWER_TYPE, casted.id(), casted);
        return config;
    }

    public static void register() {
    }
}
