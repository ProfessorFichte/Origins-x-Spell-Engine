package com.origins_se.client;

import com.origins_se.client.badge.SpellBadgeRendering;
import net.fabricmc.api.ClientModInitializer;

public class OriginsXSpellEngineClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		SpellBadgeRendering.register();
	}
}
