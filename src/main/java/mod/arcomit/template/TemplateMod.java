package mod.arcomit.template;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

/**
 * 模组主类。
 *
 * @author Mitok
 * @since 2026-02-23
 */
@Mod(TemplateMod.MODID)
public class TemplateMod {
	public static final String MODID = "template";
	public static final Logger LOGGER = LogUtils.getLogger();

	public TemplateMod(IEventBus modEventBus, ModContainer modContainer) {
		LOGGER.info("Template mod initialized!");
	}

	public static ResourceLocation prefix(String path) {
		return ResourceLocation.fromNamespaceAndPath(MODID, path);
	}
}
