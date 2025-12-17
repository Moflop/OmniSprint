package mod.arcomit.omnisprint.mixin;

import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.Input;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mixin to enable omnidirectional sprinting
 * @author Arcomit
 */
@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {

    @Shadow public Input input;

    @Shadow public abstract boolean isUnderWater();

    @Inject(method = "hasEnoughImpulseToStartSprinting", at = @At("HEAD"), cancellable = true)
    private void injectIsUsingItem(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(this.isUnderWater() ? this.input.hasForwardImpulse() :         Math.abs(this.input.forwardImpulse) >= 0.8 || Math.abs(this.input.leftImpulse) >= 0.8);
    }

    @Redirect(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z"))
    private boolean redirectIsUsingItemInAiStep(LocalPlayer player) {
        if (player.getMainHandItem().getItem() instanceof ItemSlashBlade) {
            return false;
        }
        return player.isUsingItem();
    }
}

