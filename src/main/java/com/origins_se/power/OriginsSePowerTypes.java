package com.origins_se.power;

import io.github.apace100.apoli.power.factory.PowerFactory;
import io.github.apace100.apoli.registry.ApoliRegistries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class OriginsSePowerTypes {
    public static final String NAMESPACE = "origins_se";

    public static Identifier id(String path) {
        return new Identifier(NAMESPACE, path);
    }

    public static void register() {
        register(SpellAccessPower.createFactory());
        register(SpellPoolAccessPower.createFactory());
    }

    private static void register(PowerFactory<?> factory) {
        Registry.register(ApoliRegistries.POWER_FACTORY, factory.getSerializerId(), factory);
    }
}
