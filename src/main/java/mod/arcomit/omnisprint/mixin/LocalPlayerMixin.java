package mod.arcomit.omnisprint.mixin;

import mod.arcomit.omnisprint.OmniSprintConfig;
import net.minecraft.client.player.Input;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {

    @Shadow public Input input;

    @Shadow public abstract boolean isUnderWater();

    @Inject(method = "hasEnoughImpulseToStartSprinting", at = @At("HEAD"), cancellable = true)
    private void injectHasEnoughImpulseToStartSprinting(CallbackInfoReturnable<Boolean> cir) {
        if (this.isUnderWater()) {
            // 在水下也尊重配置：只要任一被允许的方向有输入就允许开始疾跑
            boolean fwd = (this.input.forwardImpulse >= 1e-5) && OmniSprintConfig.enableForwardSprint;
            boolean back = (this.input.forwardImpulse <= -1e-5) && OmniSprintConfig.enableBackwardSprint;
            boolean left = (this.input.leftImpulse >= 1e-5) && OmniSprintConfig.enableLeftSprint;
            boolean right = (this.input.leftImpulse <= -1e-5) && OmniSprintConfig.enableRightSprint;
            cir.setReturnValue(fwd || back || left || right);
            return;
        }

        // 非水下：按阈值判断并且根据配置允许对应方向的疾跑
        boolean forward = (this.input.forwardImpulse >= 0.8f) && OmniSprintConfig.enableForwardSprint;
        boolean backward = (this.input.forwardImpulse <= -0.8f) && OmniSprintConfig.enableBackwardSprint;
        boolean left = (this.input.leftImpulse >= 0.8f) && OmniSprintConfig.enableLeftSprint;
        boolean right = (this.input.leftImpulse <= -0.8f) && OmniSprintConfig.enableRightSprint;

        cir.setReturnValue(forward || backward || left || right);
    }
}

