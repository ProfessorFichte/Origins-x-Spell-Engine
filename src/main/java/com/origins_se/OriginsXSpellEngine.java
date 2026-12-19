package com.origins_se;

import com.origins_se.badge.OriginsSeBadges;
import com.origins_se.power.OriginsSePowerTypes;
import com.origins_se.power.PowerSpellSource;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.text.Text;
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

		registerBuiltinPack("fire_wizard_example", "Fire Wizard Example");
		registerBuiltinPack("test_origins", "Origins x Spell Engine Test Origins");
	}

	private static void registerBuiltinPack(String name, String displayName) {
		ResourceManagerHelper.registerBuiltinResourcePack(
				id(name),
				FabricLoader.getInstance().getModContainer(MOD_ID).orElseThrow(),
				Text.literal(displayName),
				ResourcePackActivationType.NORMAL
		);
	}

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}
