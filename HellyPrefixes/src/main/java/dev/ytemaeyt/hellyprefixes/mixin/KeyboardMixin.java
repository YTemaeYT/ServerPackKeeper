package dev.ytemaeyt.hellyprefixes.mixin;

import dev.ytemaeyt.hellyprefixes.PrefixConfigScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Keyboard;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public abstract class KeyboardMixin {
    @Inject(method = "onKey(JIIII)V", at = @At("HEAD"))
    private void hellyprefixes$openMenu(long window, int key, int scancode, int action,
                                        int modifiers, CallbackInfo ci) {
        if (key != GLFW.GLFW_KEY_B || action != GLFW.GLFW_PRESS) return;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.currentScreen == null) {
            client.setScreen(new PrefixConfigScreen());
        }
    }
}
