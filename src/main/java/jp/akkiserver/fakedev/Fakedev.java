package jp.akkiserver.fakedev;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(Fakedev.MODID)
public class Fakedev {
    public static final String MODID = "fakedev";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Fakedev(IEventBus ignored, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, Config.SPEC);
    }
}
