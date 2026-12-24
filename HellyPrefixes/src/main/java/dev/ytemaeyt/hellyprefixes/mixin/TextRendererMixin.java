package dev.ytemaeyt.hellyprefixes.mixin;
import dev.ytemaeyt.hellyprefixes.HellyPrefixesClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import java.util.*;
@Mixin(TextRenderer.class)
public abstract class TextRendererMixin {
 private record StyledCodePoint(int value,Style style){}
 @ModifyVariable(method="draw(Lnet/minecraft/text/OrderedText;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/font/TextRenderer$TextLayerType;II)I",at=@At("HEAD"),argsOnly=true,ordinal=0)
 private OrderedText hellyprefixes$replaceRenderedText(OrderedText original){
  if(original==null)return null;List<StyledCodePoint> in=new ArrayList<>();
  original.accept((index,style,cp)->{in.add(new StyledCodePoint(cp,style));return true;});
  List<HellyPrefixesClient.Rule> rules=HellyPrefixesClient.activeRules();if(rules.isEmpty())return original;
  List<StyledCodePoint> out=new ArrayList<>();int pos=0;
  while(pos<in.size()){
   HellyPrefixesClient.Rule match=null;int length=0;
   for(HellyPrefixesClient.Rule rule:rules){int[] needle=rule.find().codePoints().toArray();if(needle.length==0||pos+needle.length>in.size())continue;
    boolean ok=true;for(int j=0;j<needle.length;j++)if(in.get(pos+j).value()!=needle[j]){ok=false;break;}
    if(ok){match=rule;length=needle.length;break;}
   }
   if(match!=null){Style style=in.get(pos).style();match.replacement().codePoints().forEach(cp->out.add(new StyledCodePoint(cp,style)));pos+=length;}
   else out.add(in.get(pos++));
  }
  return visitor->{for(int i=0;i<out.size();i++){StyledCodePoint cp=out.get(i);if(!visitor.accept(i,cp.style(),cp.value()))return false;}return true;};
 }
}