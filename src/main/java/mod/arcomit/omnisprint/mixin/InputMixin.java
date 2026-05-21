package mod.arcomit.omnisprint.mixin;

import mod.arcomit.omnisprint.OmniSprintConfig;
import net.minecraft.client.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Input.class)
public class InputMixin {

    @Shadow public float leftImpulse;
    @Shadow public float forwardImpulse;

    @Inject(method = "hasForwardImpulse", at = @At("HEAD"), cancellable = true)
    private void injectHasForwardImpulse(CallbackInfoReturnable<Boolean> cir) {
        boolean forward = this.forwardImpulse >= 1e-5 && OmniSprintConfig.enableForwardSprint;
        boolean backward = this.forwardImpulse <= -1e-5 && OmniSprintConfig.enableBackwardSprint;
        boolean left = this.leftImpulse >= 1e-5 && OmniSprintConfig.enableLeftSprint;
        boolean right = this.leftImpulse <= -1e-5 && OmniSprintConfig.enableRightSprint;

        cir.setReturnValue(forward || backward || left || right);
    }
}
