package com.origins_se.badge;

import com.origins_se.power.OriginsSePowerTypes;
import com.origins_se.power.SpellAccessPower;
import com.origins_se.power.SpellPoolAccessPower;
import io.github.apace100.apoli.power.PowerType;
import io.github.apace100.origins.badge.BadgeManager;
import io.github.apace100.origins.integration.AutoBadgeCallback;
import net.minecraft.util.Identifier;

import java.util.Set;

// Origins builds auto badges on the server and syncs them to the client,
// so the factories have to exist on both sides.
public class OriginsSeBadges {
    private static final Set<Identifier> OUR_FACTORIES = Set.of(
            OriginsSePowerTypes.id("spell_access"),
            OriginsSePowerTypes.id("spell_pool_access")
    );

    public static void register() {
        BadgeManager.register(SpellIconBadge.FACTORY);
        BadgeManager.register(SpellPoolIconBadge.FACTORY);

        AutoBadgeCallback.EVENT.register((powerId, powerType, badgeList) -> {
            if (!isOurs(powerType)) {
                return;
            }
            // Our power constructors only store the entity, so null is safe here.
            var power = powerType.create(null);
            if (power instanceof SpellAccessPower spellAccess) {
                badgeList.add(new SpellIconBadge(spellAccess.spellId()));
            } else if (power instanceof SpellPoolAccessPower spellPoolAccess) {
                badgeList.add(new SpellPoolIconBadge(spellPoolAccess.spellPoolId()));
            }
        });
    }

    private static boolean isOurs(PowerType<?> powerType) {
        return OUR_FACTORIES.contains(powerType.getFactory().getFactory().getSerializerId());
    }
}
