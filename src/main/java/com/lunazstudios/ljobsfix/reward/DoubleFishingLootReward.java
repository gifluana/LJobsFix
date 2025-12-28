package com.lunazstudios.ljobsfix.reward;


import com.daqem.arc.api.action.data.ActionData;
import com.daqem.arc.api.action.data.type.ActionDataType;
import com.daqem.arc.api.action.result.ActionResult;
import com.daqem.arc.api.reward.AbstractReward;
import com.daqem.arc.api.reward.serializer.IRewardSerializer;
import com.daqem.arc.api.reward.type.IRewardType;
import com.google.gson.JsonObject;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public final class DoubleFishingLootReward extends AbstractReward {

    private final int multiplier;

    public DoubleFishingLootReward(double chance, int priority, int multiplier) {
        super(chance, priority);
        this.multiplier = Math.max(1, multiplier);
    }

    @Override
    public ActionResult apply(ActionData data) {
        if (!passedChance(data)) return new ActionResult();

        ItemStack fished = data.getData(ActionDataType.ITEM_STACK);
        if (fished == null || fished.isEmpty()) return new ActionResult();

        if (!(data.getPlayer().arc$getPlayer() instanceof ServerPlayer player)) return new ActionResult();

        for (int i = 1; i < multiplier; i++) {
            ItemStack copy = fished.copy();
            if (!player.addItem(copy)) {
                player.drop(copy, false);
            }
        }

        return new ActionResult();
    }

    @Override
    public IRewardType<?> getType() {
        return LjobsfixRewardTypes.DOUBLE_FISHING_LOOT;
    }

    public static final class Serializer implements IRewardSerializer<DoubleFishingLootReward> {

        @Override
        public DoubleFishingLootReward fromJson(JsonObject json, double chance, int priority) {
            int multiplier = json.has("multiplier") ? json.get("multiplier").getAsInt() : 2;
            return new DoubleFishingLootReward(chance, priority, multiplier);
        }

        @Override
        public DoubleFishingLootReward fromNetwork(RegistryFriendlyByteBuf buf, double chance, int priority) {
            int multiplier = buf.readVarInt();
            return new DoubleFishingLootReward(chance, priority, multiplier);
        }

        @Override
        public void toNetwork(RegistryFriendlyByteBuf buf, DoubleFishingLootReward reward) {
            buf.writeVarInt(reward.multiplier);
        }
    }
}