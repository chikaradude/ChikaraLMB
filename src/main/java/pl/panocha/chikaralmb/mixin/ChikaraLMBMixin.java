package pl.panocha.chikaralmb.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public abstract class ChikaraLMBMixin {

    @Shadow
    private int destroyDelay;

    @Inject(
            method = {"startDestroyBlock", "continueDestroyBlock"},
            at = @At("HEAD")
    )
    private void removeMiningDelay(
            BlockPos pos,
            Direction direction,
            CallbackInfoReturnable<Boolean> cir
    ) {
        this.destroyDelay = 0;
    }
}