package tb.common.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemTobaccoPouch extends Item {
	
	public ItemTobaccoPouch() {
		setMaxStackSize(1);
	}
	
	@Override
	public ItemStack onItemRightClick(ItemStack stack, World w, EntityPlayer player) {
		
		if (!w.isRemote) {
			
		}
		
		return stack;
	}

}
