package com.origins_se.client.badge;

import com.origins_se.power.OriginsSePowerTypes;
import com.origins_se.power.SpellAccessPowerType;
import com.origins_se.power.SpellPoolAccessPowerType;
import io.github.apace100.origins.badge.BadgeManager;
import io.github.apace100.origins.integration.AutoBadgeCallback;
import net.minecraft.client.MinecraftClient;
import net.spell_engine.api.spell.registry.SpellRegistry;

// Auto-adds a spell icon badge to the origin screen for any power that doesn't define its own
public class OriginsSeBadges {
    public static final String NAMESPACE = OriginsSePowerTypes.NAMESPACE;

    public static void register() {
        BadgeManager.register(SpellIconBadge.FACTORY);
        BadgeManager.register(SpellPoolIconBadge.FACTORY);

        AutoBadgeCallback.EVENT.register((powerId, power, badgeList) -> {
            if (power.getType() instanceof SpellAccessPowerType spellAccess) {
                badgeList.add(new SpellIconBadge(spellAccess.spellId()));
            } else if (power.getType() instanceof SpellPoolAccessPowerType spellPoolAccess) {
                var world = MinecraftClient.getInstance().world;
                if (world != null) {
                    for (var entry : SpellRegistry.entries(world, spellPoolAccess.spellTag())) {
                        badgeList.add(new SpellIconBadge(entry.getKey().orElseThrow().getValue()));
                    }
                } else {
                    badgeList.add(new SpellPoolIconBadge(spellPoolAccess.spellTag()));
                }
            }
        });
    }
}
