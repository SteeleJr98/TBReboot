package tb.common.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import tb.common.inventory.InventoryTobaccoPouch;
import tb.core.TBCore;

public class ItemTobaccoPouch extends Item {
	
	public ItemTobaccoPouch() {
		setMaxStackSize(1);
	}
	
	@Override
	public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
		
		if (!world.isRemote) {
			player.openGui(TBCore.instance, 433830, world, (int) player.posX, (int) player.posY, (int) player.posZ);
		}
		
		return stack;
	}
	
	public ItemStack[] getInventory(ItemStack pouch) {
		ItemStack[] loadingStack = new ItemStack[6];
		if (pouch.hasTagCompound()) {
			NBTTagList nbtInvList = pouch.stackTagCompound.getTagList("Inventory", 10);
			for (int s = 0; s < nbtInvList.tagCount(); s++) {
				NBTTagCompound tempCompound = nbtInvList.getCompoundTagAt(s);
				int compountSlot = tempCompound.getByte("Slot");
				loadingStack[compountSlot] = ItemStack.loadItemStackFromNBT(tempCompound);
			}
		}
		return loadingStack;
	}
	
	public void setInventory(ItemStack pouch, ItemStack[] invList) {
		NBTTagList nList = new NBTTagList();
		
		int invSize = invList.length;
		
		for (int s = 0; s < invSize; s++) {
			if (invList[s] != null) {
				NBTTagCompound tempStackCompound = new NBTTagCompound();
				tempStackCompound.setByte("Slot", (byte)s);
				invList[s].writeToNBT(tempStackCompound);
				nList.appendTag(tempStackCompound);
			}
		}
		pouch.setTagInfo("Inventory", nList);
	}
	
	
}
