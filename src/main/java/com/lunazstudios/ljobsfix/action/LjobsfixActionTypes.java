package com.lunazstudios.ljobsfix.action;

import com.daqem.arc.api.action.type.ActionType;
import com.lunazstudios.ljobsfix.Ljobsfix;
import net.minecraft.resources.ResourceLocation;

public final class LjobsfixActionTypes {
    public static ActionType<FishedLootAction> ON_FISHED_LOOT;

    public static void init() {
        ON_FISHED_LOOT = ActionType.register(
                ResourceLocation.fromNamespaceAndPath(Ljobsfix.MOD_ID, "on_fished_loot"),
                new FishedLootAction.Serializer()
        );
    }
}