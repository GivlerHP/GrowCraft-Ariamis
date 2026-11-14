package growthcraft.core.integration.thaumcraft;
import java.util.*;
import java.io.*;
import java.lang.reflect.*;
import net.minecraft.item.Item;
import growthcraft.core.common.definition.ItemDefinition;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

public final class ThaumcraftAspectsSmoke {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    public static void main(String[] args)throws Exception{
        Field uf=sun.misc.Unsafe.class.getDeclaredField("theUnsafe");uf.setAccessible(true);
        sun.misc.Unsafe unsafe=(sun.misc.Unsafe)uf.get(null);
        Field instance=cpw.mods.fml.common.Loader.class.getDeclaredField("instance");instance.setAccessible(true);
        instance.set(null,unsafe.allocateInstance(cpw.mods.fml.common.Loader.class));
        Field mods=cpw.mods.fml.common.Loader.class.getDeclaredField("namedMods");mods.setAccessible(true);
        mods.set(instance.get(null),new HashMap<>());
        net.minecraft.init.Bootstrap.func_151354_b();
        final ClassLoader parent=ThaumcraftAspectsSmoke.class.getClassLoader();
        ClassLoader withoutTC=new ClassLoader(parent){
            protected Class<?> loadClass(String name,boolean resolve)throws ClassNotFoundException{
                if(name.startsWith("thaumcraft."))throw new ClassNotFoundException("Thaumcraft deliberately absent");
                if(!name.startsWith("growthcraft.") || !name.endsWith(".integration.ThaumcraftModule"))return super.loadClass(name,resolve);
                try(InputStream input=parent.getResourceAsStream(name.replace('.','/')+".class")){
                    ByteArrayOutputStream bytes=new ByteArrayOutputStream();byte[] buffer=new byte[4096];
                    for(int count;(count=input.read(buffer))!=-1;)bytes.write(buffer,0,count);
                    byte[] data=bytes.toByteArray();return defineClass(name,data,0,data.length);
                }catch(IOException error){throw new ClassNotFoundException(name,error);}
            }
        };
        for(String module:new String[]{"core","cellar","apples","bamboo","bees","fishtrap","grapes","hops","milk","rice"}){
            Object integration=withoutTC.loadClass("growthcraft."+module+".integration.ThaumcraftModule").newInstance();
            integration.getClass().getMethod("preInit").invoke(integration);
            integration.getClass().getMethod("postInit").invoke(integration);
        }
        Method tag=ThaumcraftAspects.class.getDeclaredMethod("tag",growthcraft.api.core.definition.ISubItemStackFactory.class,AspectList.class);tag.setAccessible(true);
        Item wax=new Item();AspectList aspects=new AspectList().add(Aspect.SLIME,1).add(Aspect.FIRE,1);
        tag.invoke(null,new ItemDefinition(wax),aspects);tag.invoke(null,null,aspects);
        check(ThaumcraftApi.objectTags.get(Arrays.asList(wax,32767)).getAmount(Aspect.SLIME)==1,"Wildcard tags and disabled definitions");
        ClassNode node=new ClassNode();new ClassReader(parent.getResourceAsStream("growthcraft/core/integration/thaumcraft/ThaumcraftAspects.class")).accept(node,0);
        int bottles=0,buckets=0;
        for(Object value:node.methods){MethodNode method=(MethodNode)value;if(!method.name.equals("registerBees"))continue;
            for(AbstractInsnNode insn:method.instructions.toArray())if(insn instanceof MethodInsnNode){
                MethodInsnNode call=(MethodInsnNode)insn;
                if(call.name.equals("asBottleItemStack"))bottles++;
                if(call.name.equals("asBucketItemStack"))buckets++;
            }
        }
        check(bottles==1 && buckets==1,"Honey bottle and bucket must have distinct targets");
        System.out.println("PASS all 10 modules without Thaumcraft, wildcard tags, disabled definitions and honey bucket regression");
    }
}
