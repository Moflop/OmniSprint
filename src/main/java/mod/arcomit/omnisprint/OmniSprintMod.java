package mod.arcomit.omnisprint;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/**
 * @Author: Arcomit
 * @CreateTime: 2025-08-02 16:48
 * @Description: MOD主类
 */
@SuppressWarnings("removal")
@Mod(OmniSprintMod.MODID)
public class OmniSprintMod {

    public static final String MODID = "omnisprint";
    private static final Logger LOGGER = LogUtils.getLogger();

    public OmniSprintMod() {
        LOGGER.info("OmniSprint mod initialized!");
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, OmniSprintConfig.SPEC);
    }

    public static ResourceLocation prefix(String path) {
        return new ResourceLocation(OmniSprintMod.MODID, path);
    }
}
