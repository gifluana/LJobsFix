package com.lunazstudios.ljobsfix.action;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.ItemFishedEvent;

public final class FishedLootEvents {

    @SubscribeEvent
    public void onItemFished(ItemFishedEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        for (ItemStack drop : event.getDrops()) {
            if (drop.isEmpty()) continue;

            ArcActionFire.fireOnFishedLoot(player, drop);
        }
    }
}