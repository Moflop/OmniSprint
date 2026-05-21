package mod.arcomit.omnisprint;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

/**
 * TODO：描述
 *
 * @author Arcomit
 * @since 2026-05-21
 */
@Mod.EventBusSubscriber(modid = OmniSprintMod.MODID)
public class OmniSprintConfig {
	protected static final ForgeConfigSpec SPEC;

	public static ForgeConfigSpec.BooleanValue ENABLE_FORWARD;
	public static ForgeConfigSpec.BooleanValue ENABLE_BACKWARD;
	public static ForgeConfigSpec.BooleanValue ENABLE_LEFT;
	public static ForgeConfigSpec.BooleanValue ENABLE_RIGHT;

	static {
		ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

		ENABLE_FORWARD = builder
			.comment("Enable forward sprinting (default: true)")
			.translation(OmniSprintMod.MODID + ".configuration.enable_forward_sprint")
			.define("enableForwardSprint", true);
		ENABLE_BACKWARD = builder
			.comment("Enable backward sprinting (default: true)")
			.translation(OmniSprintMod.MODID + ".configuration.enable_backward_sprint")
			.define("enableBackwardSprint", true);
		ENABLE_LEFT = builder
			.comment("Enable left sprinting (default: true)")
			.translation(OmniSprintMod.MODID + ".configuration.enable_left_sprint")
			.define("enableLeftSprint", true);
		ENABLE_RIGHT = builder
			.comment("Enable right sprinting (default: true)")
			.translation(OmniSprintMod.MODID + ".configuration.enable_right_sprint")
			.define("enableRightSprint", true);

		SPEC = builder.build();
	}
	public static boolean enableForwardSprint;
	public static boolean enableBackwardSprint;
	public static boolean enableLeftSprint;
	public static boolean enableRightSprint;

	@SubscribeEvent
	static void onLoad(final ModConfigEvent event) {
		if (event instanceof ModConfigEvent.Unloading) return;
		if (event.getConfig().getSpec() != SPEC) return;
		enableForwardSprint = ENABLE_FORWARD.get();
		enableBackwardSprint = ENABLE_BACKWARD.get();
		enableLeftSprint = ENABLE_LEFT.get();
		enableRightSprint = ENABLE_RIGHT.get();
	}
}
