package io.github.emberbocor.ranchingdispensers.mixin;

import java.util.ArrayList;
import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import io.github.emberbocor.ranchingdispensers.ranching.RanchingDispenseBehavior;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DropItemDispenseBehavior;
import net.minecraft.world.level.block.DispenserBlock;

// Priority below the default 1000: this handler runs first, so entries other mods put before the drop end up after ranching.
@Mixin(value = DispenserBlock.class, priority = 900)
public abstract class DispenserBlockMixin {
    // The given list is the shared registry value, so it is copied and never changed.
    @ModifyArg(method = "dispenseFrom", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/core/dispenser/DispenseBehavior;dispense(Ljava/lang/Iterable;Lnet/minecraft/core/dispenser/BlockSource;Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/item/ItemStack;"))
    private Iterable<DispenseBehavior> ranchingdispensers$ranchBeforeDrop(Iterable<DispenseBehavior> behaviors) {
        List<DispenseBehavior> ordered = new ArrayList<>();
        boolean added = false;
        for (DispenseBehavior behavior : behaviors) {
            if (!added && behavior instanceof DropItemDispenseBehavior) {
                ordered.add(RanchingDispenseBehavior.INSTANCE);
                added = true;
            }
            ordered.add(behavior);
        }
        return ordered;
    }
}
