package jp.akkiserver.fakedev.mixin;

import com.mojang.blaze3d.platform.GlUtil;
import jp.akkiserver.fakedev.Config;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(DebugScreenOverlay.class)
public abstract class DebugScreenOverlayMixin {
    @Redirect(method = "getSystemInformation", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/GlUtil;getCpuInfo()Ljava/lang/String;"))
    private String fakeMyDeviceF3$$redirectCpuInfo() {
        return fakeMyDeviceF3$$resolve(Config.CPU.get(), GlUtil.getCpuInfo());
    }

    @Redirect(method = "getSystemInformation", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/GlUtil;getVendor()Ljava/lang/String;"))
    private String fakeMyDeviceF3$$redirectVendor() {
        return fakeMyDeviceF3$$resolve(Config.GPU_VENDOR.get(), GlUtil.getVendor());
    }

    @Redirect(method = "getSystemInformation", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/GlUtil;getRenderer()Ljava/lang/String;"))
    private String fakeMyDeviceF3$$redirectRenderer() {
        return fakeMyDeviceF3$$resolve(Config.GPU_RENDERER.get(), GlUtil.getRenderer());
    }

    @Redirect(method = "getSystemInformation", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/GlUtil;getOpenGLVersion()Ljava/lang/String;"))
    private String fakeMyDeviceF3$$redirectOpenGLVersion() {
        return fakeMyDeviceF3$$resolve(Config.GPU_VERSION.get(), GlUtil.getOpenGLVersion());
    }

    @Unique
    private static String fakeMyDeviceF3$$resolve(String configured, String original) {
        return Config.ENABLE.getAsBoolean() && !configured.isBlank() ? configured : original;
    }
}