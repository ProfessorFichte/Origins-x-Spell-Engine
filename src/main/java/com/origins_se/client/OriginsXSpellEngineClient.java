package com.origins_se.client;

import com.origins_se.client.badge.OriginsSeBadges;
import net.fabricmc.api.ClientModInitializer;

public class OriginsXSpellEngineClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		OriginsSeBadges.register();
	}
}