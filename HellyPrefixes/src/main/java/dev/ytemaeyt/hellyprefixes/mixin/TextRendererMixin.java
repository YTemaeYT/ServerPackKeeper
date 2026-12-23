package dev.ytemaeyt.hellyprefixes.mixin;

import dev.ytemaeyt.hellyprefixes.HellyPrefixesClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(TextRenderer.class)
public abstract class TextRendererMixin {
    @ModifyVariable(
            method = "draw(Lnet/minecraft/text/OrderedText;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/font/TextRenderer$TextLayerType;II)I",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0
    )
    private OrderedText hellyprefixes$replaceRenderedText(OrderedText original) {
        if (original == null) return null;
        StringBuilder plain = new StringBuilder();
        original.accept((index, style, codePoint) -> {
            plain.appendCodePoint(codePoint);
            return true;
        });
        String changed = HellyPrefixesClient.replace(plain.toString());
        if (changed.equals(plain.toString())) return original;
        return Text.literal(changed).asOrderedText();
    }
}
