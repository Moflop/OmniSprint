package mod.arcomit.omnisprint;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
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
        // 全方向疾跑通过Mixin实现，无需手动注册
        LOGGER.info("OmniSprint mod initialized - Omnidirectional sprinting enabled via Mixin!");
    }

    public static ResourceLocation prefix(String path) {
        return new ResourceLocation(OmniSprintMod.MODID, path);
    }
}
