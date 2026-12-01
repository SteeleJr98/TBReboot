package tb.common.event;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;

public class PlayerSmokeEvent extends PlayerEvent {

	public final int smokeID;
	
	public PlayerSmokeEvent(EntityPlayer player, int smokeID) {
		super(player);
		this.smokeID = smokeID;
	}

}
