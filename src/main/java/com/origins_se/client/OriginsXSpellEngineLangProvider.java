package com.origins_se.client;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class OriginsXSpellEngineLangProvider extends FabricLanguageProvider {
	public OriginsXSpellEngineLangProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
		super(output, "en_us", registryLookup);
	}

	@Override
	public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, TranslationBuilder builder) {
		builder.add("power.origins_se.spell_access.name", "Spell Access");
		builder.add("power.origins_se.spell_access.description", "Grants access to a specific spell.");
		builder.add("power.origins_se.spell_pool_access.name", "Spell Pool Access");
		builder.add("power.origins_se.spell_pool_access.description", "Grants access to a pool of spells.");
	}
}
