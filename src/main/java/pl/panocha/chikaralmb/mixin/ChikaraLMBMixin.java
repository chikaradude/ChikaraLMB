package pl.panocha.chikaralmb.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public abstract class ChikaraLMBMixin {

    @Unique
    private int chikaralmb$blocksBroken;

    @Unique
    private boolean chikaralmb$wasHeld;

    @Inject(
            method = "destroyBlock",
            at = @At("RETURN")
    )
    private void chikaralmb$countBlocks(
            BlockPos pos,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (cir.getReturnValue()) {
            chikaralmb$blocksBroken++;
        }
    }

    @ModifyConstant(
            method = "continueDestroyBlock",
            constant = @Constant(intValue = 5, ordinal = 1)
    )
    private int chikaralmb$modifyDestroyDelay(int original) {
        return Math.max(0, original - Math.max(0, chikaralmb$blocksBroken - 2));
    }

    @Inject(
            method = "tick",
            at = @At("HEAD")
    )
    private void chikaralmb$resetOnRelease(CallbackInfo ci) {
        boolean isHeld = Minecraft.getInstance().options.keyAttack.isDown();

        if (chikaralmb$wasHeld && !isHeld) {
            chikaralmb$blocksBroken = 0;
        }

        chikaralmb$wasHeld = isHeld;
    }
}