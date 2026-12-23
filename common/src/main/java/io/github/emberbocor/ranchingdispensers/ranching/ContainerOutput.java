package io.github.emberbocor.ranchingdispensers.ranching;

import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DropItemDispenseBehavior;
import net.minecraft.world.item.ItemStack;

final class ContainerOutput {
    private ContainerOutput() {
    }

    static ItemStack consume(BlockSource source, ItemStack input, ItemStack output) {
        input.consume(1, null);
        if (input.isEmpty()) {
            return output;
        }
        ItemStack remainder = source.blockEntity().insertItem(output);
        if (!remainder.isEmpty()) {
            // The outer dispense call supplies the pulse's sound and animation once.
            DropItemDispenseBehavior.spawnItem(source, remainder);
        }
        return input;
    }
}
