package jp.akkiserver.fakedev;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLE = BUILDER.define("enable", true);
    public static final ModConfigSpec.ConfigValue<String> CPU = BUILDER.define("cpuName", "24x Intel(R) Core(TM) Ultra 9 285K");
    public static final ModConfigSpec.ConfigValue<String> GPU_VENDOR = BUILDER.define("gpuVendor", "NVIDIA Corporation");
    public static final ModConfigSpec.ConfigValue<String> GPU_RENDERER = BUILDER.define("gpuRenderer", "NVIDIA GeForce RTX 5090/PCIe/SSE2");
    public static final ModConfigSpec.ConfigValue<String> GPU_VERSION = BUILDER.define("gpuVersion", "4.6.0 NVIDIA 621.47");

    static final ModConfigSpec SPEC = BUILDER.build();
}
