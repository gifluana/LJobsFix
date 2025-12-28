package com.lunazstudios.ljobsfix.reward;

import com.daqem.arc.api.reward.type.IRewardType;
import com.daqem.arc.api.reward.type.RewardType;
import com.lunazstudios.ljobsfix.Ljobsfix;
import net.minecraft.resources.ResourceLocation;

public final class LjobsfixRewardTypes {
    public static IRewardType<DoubleFishingLootReward> DOUBLE_FISHING_LOOT;

    public static void init() {
        DOUBLE_FISHING_LOOT = RewardType.register(
                ResourceLocation.fromNamespaceAndPath(Ljobsfix.MOD_ID, "double_fishing_loot"),
                new DoubleFishingLootReward.Serializer()
        );
    }
}