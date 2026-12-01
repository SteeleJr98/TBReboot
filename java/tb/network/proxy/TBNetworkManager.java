 package tb.network.proxy;
 
 import cpw.mods.fml.common.network.NetworkRegistry;
 import cpw.mods.fml.common.network.simpleimpl.IMessage;
 import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
 import cpw.mods.fml.common.network.simpleimpl.MessageContext;
 import io.netty.channel.ChannelHandler.Sharable;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagCompound;
 import net.minecraft.world.World;
 import tb.core.TBCore;
 
 
 
 @Sharable
 public class TBNetworkManager
   implements IMessageHandler<PacketTB, IMessage>
 {
   public IMessage onMessage(PacketTB message, MessageContext ctx) {
     if (message.id == 0) {
       
       NBTTagCompound tag = message.sent;
       World w = TBCore.proxy.clientWorld();
       w.playSound(tag.getDouble("x"), tag.getDouble("y"), tag.getDouble("z"), tag.getString("snd"), tag.getFloat("v"), tag.getFloat("p"), false);
     }
     if (message.id == 1) {
    	 NBTTagCompound tag = message.sent;
    	 TBClient.doClientEffects(tag.getByte("effect"));
     }

     return null;
   }
 
   
   public static void playSoundOnServer(World w, String sound, double x, double y, double z, float volume, float pitch) {
     NBTTagCompound tg = new NBTTagCompound();
     tg.setString("snd", sound);
     tg.setDouble("x", x);
     tg.setDouble("y", y);
     tg.setDouble("z", z);
     tg.setFloat("v", volume);
     tg.setFloat("p", pitch);
     TBCore.network.sendToAllAround(new PacketTB(tg, 0), new NetworkRegistry.TargetPoint(w.provider.dimensionId, x, y, z, 32.0D));
   }
   
   public static void updateClientShader(EntityPlayer player, int effect) {
	   NBTTagCompound tg = new NBTTagCompound();
	   tg.setByte("effect", (byte)effect);
	   TBCore.network.sendTo(new PacketTB(tg, 1), (EntityPlayerMP) player);
   }
   

   
 }


