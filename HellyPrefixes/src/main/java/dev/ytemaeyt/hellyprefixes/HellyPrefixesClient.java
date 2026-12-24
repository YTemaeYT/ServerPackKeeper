package dev.ytemaeyt.hellyprefixes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import java.io.*; import java.nio.file.*; import java.util.*;
public final class HellyPrefixesClient implements ClientModInitializer {
 private static final Properties CONFIG=new Properties();
 private static final List<Rule> RULES=new ArrayList<>();
 private static boolean enabled=true;
 public record Rule(String find,String replacement){}
 public void onInitializeClient(){load();}
 public static List<Rule> activeRules(){return enabled?RULES.stream().filter(r->!r.find().isEmpty()).toList():List.of();}
 public static int getRuleCount(){return RULES.size();}
 public static String findText(int i){return i>=0&&i<RULES.size()?RULES.get(i).find():"";}
 public static String replacementText(int i){return i>=0&&i<RULES.size()?RULES.get(i).replacement():"";}
 public static boolean isEnabled(){return enabled;}
 public static void updateRule(int i,String a,String b){if(i>=0&&i<RULES.size()){RULES.set(i,new Rule(a==null?"":a,b==null?"":b));save();}}
 public static void setEnabled(boolean v){enabled=v;save();}
 public static void addRule(){RULES.add(new Rule("",""));save();}
 public static void removeRule(int i){if(i>=0&&i<RULES.size())RULES.remove(i);if(RULES.isEmpty())RULES.add(new Rule("",""));save();}
 private static Path configPath(){return MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("hellyprefixes.properties");}
 private static void load(){
  Path p=configPath(); if(!Files.isRegularFile(p)){RULES.add(new Rule("Игрок","Император"));return;}
  try(InputStream in=Files.newInputStream(p)){CONFIG.load(in);enabled=Boolean.parseBoolean(CONFIG.getProperty("enabled","true"));
   int n=Integer.parseInt(CONFIG.getProperty("rules.count","0"));
   if(n>0){for(int i=0;i<n;i++)RULES.add(new Rule(CONFIG.getProperty("rule."+i+".find",""),CONFIG.getProperty("rule."+i+".replacement","")));}
   else RULES.add(new Rule(CONFIG.getProperty("find","Игрок"),CONFIG.getProperty("replacement","Император")));
   if(RULES.isEmpty())RULES.add(new Rule("",""));
  }catch(IOException|NumberFormatException e){System.err.println("[HellyPrefixes] Config load failed: "+e.getMessage());if(RULES.isEmpty())RULES.add(new Rule("Игрок","Император"));}
 }
 private static void save(){
  Path p=configPath();try{Files.createDirectories(p.getParent());CONFIG.setProperty("enabled",Boolean.toString(enabled));CONFIG.setProperty("rules.count",Integer.toString(RULES.size()));
   for(int i=0;i<RULES.size();i++){CONFIG.setProperty("rule."+i+".find",RULES.get(i).find());CONFIG.setProperty("rule."+i+".replacement",RULES.get(i).replacement());}
   CONFIG.remove("find");CONFIG.remove("replacement");try(OutputStream out=Files.newOutputStream(p)){CONFIG.store(out,"HellyPrefixes local replacement rules");}
  }catch(IOException e){System.err.println("[HellyPrefixes] Config save failed: "+e.getMessage());}
 }
}