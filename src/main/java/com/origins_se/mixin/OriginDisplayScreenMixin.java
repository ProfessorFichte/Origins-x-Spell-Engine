package com.origins_se.mixin;

import com.origins_se.client.badge.SpellIconBadge;
import com.origins_se.power.SpellPoolAccessPowerType;
import io.github.apace100.apoli.power.PowerManager;
import io.github.apace100.origins.badge.Badge;
import io.github.apace100.origins.badge.BadgeManager;
import io.github.apace100.origins.screen.OriginDisplayScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;
import net.spell_engine.api.spell.registry.SpellRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.ArrayList;
import java.util.List;

// Expands a spell pool's combined fallback badge into one badge per spell
@Mixin(OriginDisplayScreen.class)
public abstract class OriginDisplayScreenMixin {
    @Redirect(
            method = "renderDescriptionAndBadges",
            at = @At(
                    value = "INVOKE",
                    target = "Lio/github/apace100/origins/badge/BadgeManager;getPowerBadges(Lnet/minecraft/util/Identifier;)Ljava/util/List;"
            )
    )
    private List<Badge> origins_se$expandSpellPoolBadges(Identifier powerId) {
        var power = PowerManager.getNullable(powerId);
        var world = MinecraftClient.getInstance().world;
        if (world != null && power != null && power.getType() instanceof SpellPoolAccessPowerType spellPoolAccess) {
            List<Badge> badges = new ArrayList<>();
            for (var entry : SpellRegistry.entries(world, spellPoolAccess.spellTag())) {
                badges.add(new SpellIconBadge(entry.getKey().orElseThrow().getValue()));
            }
            return badges;
        }
        return BadgeManager.getPowerBadges(powerId);
    }
}
