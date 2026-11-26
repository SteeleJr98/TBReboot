package tb.common.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.world.World;
import tb.init.TBItems;

public class ItemDebugBucket extends Item {
	@Override
	public boolean hasEffect(ItemStack stack) {
		return true;
	}
	
	public boolean onItemUse(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int p_77648_7_, float hitX, float hitY, float hitZ) {
		
		if (!stack.hasTagCompound()) {
			String locationString = x + ":" + y + ":" + z;
			ItemStack newStack = new ItemStack(TBItems.debugBucket);
			newStack.setTagInfo("loc", (NBTBase) new NBTTagString(locationString));
			
			player.inventory.setInventorySlotContents(player.inventory.currentItem, newStack);
		}
		
		return true;
	}
}
