package com.origins_se.badge;

import com.origins_se.power.SpellAccessPowerType;
import com.origins_se.power.SpellPoolAccessPowerType;
import io.github.apace100.origins.badge.BadgeManager;
import io.github.apace100.origins.integration.AutoBadgeCallback;

// Origins builds auto badges on the server and syncs them to the client,
// so the factories have to exist on both sides.
public class OriginsSeBadges {

    public static void register() {
        BadgeManager.register(SpellIconBadge.FACTORY);
        BadgeManager.register(SpellPoolIconBadge.FACTORY);

        AutoBadgeCallback.EVENT.register((powerId, power, badgeList) -> {
            if (power.getType() instanceof SpellAccessPowerType spellAccess) {
                badgeList.add(new SpellIconBadge(spellAccess.spellId()));
            } else if (power.getType() instanceof SpellPoolAccessPowerType spellPoolAccess) {
                badgeList.add(new SpellPoolIconBadge(spellPoolAccess.spellTag()));
            }
        });
    }
}
