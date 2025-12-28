package com.lunazstudios.ljobsfix.action;

import com.daqem.arc.api.action.data.ActionDataBuilder;
import com.daqem.arc.api.action.data.type.ActionDataType;
import com.daqem.arc.api.player.ArcServerPlayer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public final class ArcActionFire {

    public static void fireOnFishedLoot(ServerPlayer player, ItemStack drop) {
        if (!(player instanceof ArcServerPlayer arcPlayer)) return;

        new ActionDataBuilder(arcPlayer, LjobsfixActionTypes.ON_FISHED_LOOT)
                .withData(ActionDataType.ITEM_STACK, drop)
                .build()
                .sendToAction();
    }

    private ArcActionFire() {}
}
