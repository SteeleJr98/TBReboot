package tb.common.event;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.logging.log4j.Level;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.common.gameevent.TickEvent.Phase;
import cpw.mods.fml.common.gameevent.TickEvent.PlayerTickEvent;
import cpw.mods.fml.common.gameevent.TickEvent.ServerTickEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingEvent.LivingUpdateEvent;
import tb.core.TBCore;
import tb.network.proxy.TBNetworkManager;
import tb.utils.TBUtils;
import tb.utils.TBConfig;

public class TBPlayerWatcher {

	private final Map<String, Long> lastSmoke = new HashMap<String, Long>();
	
	@SubscribeEvent
	public void onPlayerSmokeEvent(PlayerSmokeEvent event) {
		if (event.smokeID == 10) {//funny tobacco
			if (!event.entityPlayer.worldObj.isRemote) {
				lastSmoke.put(event.entityPlayer.getDisplayName(), System.currentTimeMillis());
			}
		}
	}
	
	@SubscribeEvent
	public void checkLastSmoke(LivingUpdateEvent event) {
		if (!(event.entityLiving instanceof EntityPlayer)) {return;}
		EntityPlayer player = (EntityPlayer) event.entityLiving;
		if (!player.worldObj.isRemote && player.ticksExisted % 20 == 0) {
			if (lastSmoke.size() > 0) {
				if (lastSmoke.containsKey(player.getDisplayName())) {
					if (System.currentTimeMillis() - lastSmoke.get(player.getDisplayName()) > (TBConfig.funnyShaderLength * 1000)) {
						TBNetworkManager.updateClientShader(player, 0);
						lastSmoke.remove(player.getDisplayName());
					}
				}
			}
		}
	}
	
	
	@SubscribeEvent
	public void loginSmokeCheck(EntityJoinWorldEvent event) {
		if (!(event.entity instanceof EntityPlayer)) {return;}
		EntityPlayer player = (EntityPlayer) event.entity;
		if (!player.worldObj.isRemote) {
			if (!(lastSmoke.containsKey(player.getDisplayName()))) {
				TBNetworkManager.updateClientShader(player, 0);
			}
		}
	}
}
