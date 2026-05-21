package mod.arcomit.omnisprint;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

/**
 * 模组主类。
 *
 * @author Mitok
 * @since 2026-02-23
 */
@Mod(OmniSprintMod.MODID)
public class OmniSprintMod {
	public static final String MODID = "omnisprint";
	public static final Logger LOGGER = LogUtils.getLogger();

	public OmniSprintMod(IEventBus modEventBus, ModContainer modContainer) {
		LOGGER.info("OmniSprint mod initialized!");
		modContainer.registerConfig(ModConfig.Type.CLIENT, OmniSprintConfig.SPEC);
	}

	public static ResourceLocation prefix(String path) {
		return ResourceLocation.fromNamespaceAndPath(MODID, path);
	}
}
