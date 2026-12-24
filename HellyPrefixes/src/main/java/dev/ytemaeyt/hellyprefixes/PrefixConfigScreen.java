package dev.ytemaeyt.hellyprefixes;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
public final class PrefixConfigScreen extends Screen {
 private TextFieldWidget findField,replacementField; private int selectedRule;
 public PrefixConfigScreen(){super(Text.literal("HellyPrefixes"));}
 @Override protected void init(){
  int c=width/2,n=HellyPrefixesClient.getRuleCount();if(n==0){HellyPrefixesClient.addRule();n=1;}selectedRule=Math.max(0,Math.min(selectedRule,n-1));
  addDrawableChild(ButtonWidget.builder(Text.literal("Правило "+(selectedRule+1)+" / "+n),b->{}).dimensions(c-65,height/2-91,130,20).build());
  findField=new TextFieldWidget(textRenderer,c-120,height/2-48,240,20,Text.literal("Что заменить"));findField.setMaxLength(128);findField.setText(HellyPrefixesClient.findText(selectedRule));addDrawableChild(findField);
  replacementField=new TextFieldWidget(textRenderer,c-120,height/2-8,240,20,Text.literal("На что заменить"));replacementField.setMaxLength(128);replacementField.setText(HellyPrefixesClient.replacementText(selectedRule));addDrawableChild(replacementField);
  addDrawableChild(ButtonWidget.builder(Text.literal("←"),b->change(-1)).dimensions(c-120,height/2+25,38,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("→"),b->change(1)).dimensions(c-78,height/2+25,38,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("+ Добавить"),b->{saveCurrent();HellyPrefixesClient.addRule();selectedRule=HellyPrefixesClient.getRuleCount()-1;rebuild();}).dimensions(c-32,height/2+25,90,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("− Удалить"),b->{saveCurrent();HellyPrefixesClient.removeRule(selectedRule);selectedRule=Math.max(0,selectedRule-1);rebuild();}).dimensions(c+62,height/2+25,90,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal(HellyPrefixesClient.isEnabled()?"Замена: ВКЛ":"Замена: ВЫКЛ"),b->{saveCurrent();HellyPrefixesClient.setEnabled(!HellyPrefixesClient.isEnabled());rebuild();}).dimensions(c-120,height/2+53,112,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("Сохранить"),b->{saveCurrent();close();}).dimensions(c-2,height/2+53,122,20).build());
 }
 private void saveCurrent(){if(findField!=null&&replacementField!=null)HellyPrefixesClient.updateRule(selectedRule,findField.getText(),replacementField.getText());}
 private void change(int d){saveCurrent();selectedRule=Math.max(0,Math.min(HellyPrefixesClient.getRuleCount()-1,selectedRule+d));rebuild();}
 private void rebuild(){clearChildren();init();}
 @Override public void render(DrawContext ctx,int mx,int my,float delta){
  renderBackground(ctx,mx,my,delta);ctx.drawCenteredTextWithShadow(textRenderer,title,width/2,height/2-91,0xFFFFFF);
  ctx.drawTextWithShadow(textRenderer,Text.literal("Найти:"),width/2-120,height/2-62,0xAAAAAA);
  ctx.drawTextWithShadow(textRenderer,Text.literal("Заменить на:"),width/2-120,height/2-22,0xAAAAAA);super.render(ctx,mx,my,delta);
 }
}