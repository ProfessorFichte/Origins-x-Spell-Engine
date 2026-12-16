package com.origins_se;

import com.origins_se.badge.OriginsSeBadges;
import com.origins_se.power.OriginsSePowerTypes;
import com.origins_se.power.PowerSpellSource;
import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OriginsXSpellEngine implements ModInitializer {
	public static final String MOD_ID = "origins_se";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		OriginsSePowerTypes.register();
		PowerSpellSource.register();
		OriginsSeBadges.register();

	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
