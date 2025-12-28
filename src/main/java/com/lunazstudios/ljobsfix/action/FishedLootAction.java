package com.lunazstudios.ljobsfix.action;

import com.daqem.arc.api.action.AbstractAction;
import com.daqem.arc.api.action.holder.type.IActionHolderType;
import com.daqem.arc.api.action.serializer.IActionSerializer;
import com.daqem.arc.api.action.type.IActionType;
import com.daqem.arc.api.condition.ICondition;
import com.daqem.arc.api.reward.IReward;
import com.daqem.jobsplus.integration.arc.action.actions.job.JobExpAction;
import com.google.gson.JsonObject;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

public final class FishedLootAction extends AbstractAction {
    public FishedLootAction(ResourceLocation location, ResourceLocation actionHolderLocation, IActionHolderType<?> actionHolderType, boolean performOnClient, List<IReward> rewards, List<ICondition> conditions) {
        super(location, actionHolderLocation, actionHolderType, performOnClient, rewards, conditions);
    }

    public IActionType<?> getType() {
        return LjobsfixActionTypes.ON_FISHED_LOOT;
    }

    public static class Serializer implements IActionSerializer<FishedLootAction> {

        @Override
        public FishedLootAction fromJson(ResourceLocation location,
                                         JsonObject jsonObject,
                                         ResourceLocation actionHolderLocation,
                                         IActionHolderType<?> actionHolderType,
                                         boolean performOnClient,
                                         List<IReward> rewards,
                                         List<ICondition> conditions) {
            return new FishedLootAction(
                    location,
                    actionHolderLocation,
                    actionHolderType,
                    performOnClient,
                    rewards,
                    conditions
            );
        }

        @Override
        public FishedLootAction fromNetwork(ResourceLocation location,
                                            RegistryFriendlyByteBuf buf,
                                            ResourceLocation actionHolderLocation,
                                            IActionHolderType<?> actionHolderType,
                                            boolean performOnClient,
                                            List<IReward> rewards,
                                            List<ICondition> conditions) {
            return new FishedLootAction(
                    location,
                    actionHolderLocation,
                    actionHolderType,
                    performOnClient,
                    rewards,
                    conditions
            );
        }

        @Override
        public void toNetwork(RegistryFriendlyByteBuf friendlyByteBuf, FishedLootAction type) {
            IActionSerializer.super.toNetwork(friendlyByteBuf, type);
        }
    }
}
