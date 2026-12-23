package dev.ytemaeyt.hellyprefixes;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public final class PrefixConfigScreen extends Screen {
    private TextFieldWidget findField;
    private TextFieldWidget replacementField;

    public PrefixConfigScreen() {
        super(Text.literal("HellyPrefixes"));
    }

    @Override
    protected void init() {
        int center = width / 2;
        findField = new TextFieldWidget(textRenderer, center - 110, height / 2 - 48, 220, 20,
                Text.literal("Что заменять"));
        findField.setMaxLength(64);
        findField.setText(HellyPrefixesClient.findText());
        addDrawableChild(findField);

        replacementField = new TextFieldWidget(textRenderer, center - 110, height / 2 - 8, 220, 20,
                Text.literal("На что заменять"));
        replacementField.setMaxLength(64);
        replacementField.setText(HellyPrefixesClient.replacementText());
        addDrawableChild(replacementField);

        addDrawableChild(ButtonWidget.builder(
                Text.literal(HellyPrefixesClient.isEnabled() ? "Замена: ВКЛ" : "Замена: ВЫКЛ"),
                button -> {
                    boolean next = !HellyPrefixesClient.isEnabled();
                    HellyPrefixesClient.update(findField.getText(), replacementField.getText(), next);
                    button.setMessage(Text.literal(next ? "Замена: ВКЛ" : "Замена: ВЫКЛ"));
                }).dimensions(center - 105, height / 2 + 28, 100, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Сохранить"), button -> {
            HellyPrefixesClient.update(findField.getText(), replacementField.getText(),
                    HellyPrefixesClient.isEnabled());
            close();
        }).dimensions(center + 5, height / 2 + 28, 100, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Закрыть"), button -> close())
                .dimensions(center - 50, height / 2 + 58, 100, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 88, 0xFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("Найти текст:"), width / 2 - 110,
                height / 2 - 62, 0xAAAAAA);
        context.drawTextWithShadow(textRenderer, Text.literal("Заменить на:"), width / 2 - 110,
                height / 2 - 22, 0xAAAAAA);
        super.render(context, mouseX, mouseY, delta);
    }
}
