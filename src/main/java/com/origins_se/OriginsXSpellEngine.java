package com.origins_se;

import com.origins_se.power.OriginsSePowerTypes;
import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

public class OriginsXSpellEngine implements ModInitializer {
	public static final String MOD_ID = "origins_se";

	@Override
	public void onInitialize() {
		OriginsSePowerTypes.register();
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
