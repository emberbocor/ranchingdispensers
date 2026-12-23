package io.github.emberbocor.ranchingdispensers.ranching;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;

/** Tried right before an item is thrown out. Never registered, so it is not saved or sent to clients. */
public final class RanchingDispenseBehavior implements DispenseBehavior {
    public static final RanchingDispenseBehavior INSTANCE = new RanchingDispenseBehavior();
    private static final MapCodec<RanchingDispenseBehavior> CODEC = MapCodec.unit(INSTANCE);

    private RanchingDispenseBehavior() {
    }

    @Override
    public DispenseResult execute(BlockSource source, ItemStack stack) {
        ItemStack result = RanchingActions.dispense(source, stack);
        return result == null ? DispenseResult.failure() : DispenseResult.success(result);
    }

    @Override
    public MapCodec<RanchingDispenseBehavior> codec() {
        return CODEC;
    }
}
