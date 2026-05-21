package mod.arcomit.omnisprint;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * TODO：描述
 *
 * @author Arcomit
 * @since 2026-05-21
 */
@EventBusSubscriber(modid = OmniSprintMod.MODID)
public class OmniSprintConfig {
	protected static final ModConfigSpec SPEC;

	public static ModConfigSpec.BooleanValue ENABLE_FORWARD;
	public static ModConfigSpec.BooleanValue ENABLE_BACKWARD;
	public static ModConfigSpec.BooleanValue ENABLE_LEFT;
	public static ModConfigSpec.BooleanValue ENABLE_RIGHT;

	static {
		ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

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
