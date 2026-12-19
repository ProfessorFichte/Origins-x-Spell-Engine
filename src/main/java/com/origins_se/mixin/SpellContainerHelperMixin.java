package com.origins_se.mixin;

import com.origins_se.OriginsXSpellEngine;
import com.origins_se.power.SpellAccessPower;
import com.origins_se.power.SpellPoolAccessPower;
import io.github.apace100.apoli.component.PowerHolderComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.spell_engine.api.spell.SpellContainer;
import net.spell_engine.internals.SpellContainerHelper;
import net.spell_engine.internals.SpellRegistry;
import net.spell_power.api.SpellSchool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

// Reads the powers live instead of caching them in onGained:
// that only runs server-side, synced client powers never get it.
@Mixin(SpellContainerHelper.class)
public abstract class SpellContainerHelperMixin {
    @Unique
    private static final Set<Identifier> origins_se$warnedPools = ConcurrentHashMap.newKeySet();

    @Inject(
            method = "getEquipped(Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/player/PlayerEntity;)Lnet/spell_engine/api/spell/SpellContainer;",
            at = @At("RETURN"),
            cancellable = true
    )
    private static void origins_se$mergeGrantedSpells(ItemStack heldItemStack, PlayerEntity player, CallbackInfoReturnable<SpellContainer> cir) {
        var original = cir.getReturnValue();
        if (original == null) {
            return;
        }
        // getEquipped drops is_proxy from its result, only the held item's own container still has it.
        var held = SpellContainerHelper.containerFromItemStack(heldItemStack);
        if (held == null || !held.is_proxy) {
            return;
        }

        var combined = new LinkedHashSet<String>(original.spell_ids);
        for (var power : PowerHolderComponent.getPowers(player, SpellAccessPower.class)) {
            if (origins_se$matchesContent(power.spellId(), held.content)) {
                combined.add(power.spellId().toString());
            }
        }
        for (var power : PowerHolderComponent.getPowers(player, SpellPoolAccessPower.class)) {
            var pool = SpellRegistry.spellPool(power.spellPoolId());
            if (pool.spellIds().isEmpty()) {
                if (origins_se$warnedPools.add(power.spellPoolId())) {
                    OriginsXSpellEngine.LOGGER.warn("Spell pool {} doesn't exist or is empty, the power grants no spells", power.spellPoolId());
                }
                continue;
            }
            for (var spellId : pool.spellIds()) {
                if (origins_se$matchesContent(spellId, held.content)) {
                    combined.add(spellId.toString());
                }
            }
        }
        if (combined.size() == original.spell_ids.size()) {
            return;
        }

        cir.setReturnValue(new SpellContainer(original.content, original.is_proxy, original.pool, combined.size(), new ArrayList<>(combined)));
    }

    @Unique
    private static boolean origins_se$matchesContent(Identifier spellId, SpellContainer.ContentType content) {
        var spell = SpellRegistry.getSpell(spellId);
        if (spell == null) {
            return false;
        }
        var isArchery = spell.school != null && spell.school.archetype == SpellSchool.Archetype.ARCHERY;
        return content == (isArchery ? SpellContainer.ContentType.ARCHERY : SpellContainer.ContentType.MAGIC);
    }
}
