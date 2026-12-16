package com.origins_se.power;

import io.github.apace100.apoli.component.PowerHolderComponent;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.spell_engine.internals.container.SpellContainerSource;

import java.util.ArrayList;
import java.util.List;

// Spell Engine asks this source for the containers of a player, on client and server.
public final class PowerSpellSource {
    public static final String NAME = "origins_se:powers";

    private PowerSpellSource() {
    }

    public static void register() {
        SpellContainerSource.addSource(new SpellContainerSource.Entry(NAME, PowerSpellSource::containers, PowerSpellSource::grantKeys));
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resourceManager, success) ->
                server.getPlayerManager().getPlayerList().forEach(PowerSpellSource::refresh));
    }

    public static void refresh(PlayerEntity player) {
        SpellContainerSource.setDirty(player, NAME);
    }

    private static List<SpellContainerSource.SourcedContainer> containers(PlayerEntity player, String name) {
        List<SpellContainerSource.SourcedContainer> containers = new ArrayList<>();
        for (SpellGrantPowerType power : activeGrants(player)) {
            containers.add(new SpellContainerSource.SourcedContainer(power.grantKey(), null, power.createContainer(player.getWorld())));
        }
        return containers;
    }

    private static List<String> grantKeys(PlayerEntity player) {
        return activeGrants(player).stream().map(SpellGrantPowerType::grantKey).toList();
    }

    private static List<SpellGrantPowerType> activeGrants(PlayerEntity player) {
        return PowerHolderComponent.getPowerTypes(player, SpellGrantPowerType.class);
    }
}
