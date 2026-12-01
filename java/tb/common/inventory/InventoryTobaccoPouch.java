package tb.common.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import tb.common.item.TBTobacco;

public class InventoryTobaccoPouch implements IInventory {
	
	public ItemStack[] inventory;
	private Container pouchContainer;
	
	public InventoryTobaccoPouch(Container pouch) {
		this.inventory = new ItemStack[6];
		this.pouchContainer = pouch;
	}

	@Override
	public int getSizeInventory() {
		return this.inventory.length;
	}

	@Override
	public ItemStack getStackInSlot(int slot) {
		return (slot >= getSizeInventory() ? null : this.inventory[slot]);
	}

	@Override
	public ItemStack decrStackSize(int slot, int amount) {
		if (this.inventory[slot] != null) {
			if ((this.inventory[slot]).stackSize <= amount) {
				ItemStack retStack = this.inventory[slot];
				this.inventory[slot] = null;
				this.pouchContainer.onCraftMatrixChanged(this);
				return retStack;
			}
			
			ItemStack splitStack = this.inventory[slot].splitStack(amount);
			if ((this.inventory[slot]).stackSize == 0) {
				this.inventory[slot] = null;
			}
			
			this.pouchContainer.onCraftMatrixChanged(this);
			return splitStack;
		}
		return null;
	}

	@Override
	public ItemStack getStackInSlotOnClosing(int slot) {
		
		if (this.inventory[slot] != null) {
			ItemStack retStack = this.inventory[slot];
			this.inventory[slot] = null;
			return retStack;
		}
		
		return null;
	}

	@Override
	public void setInventorySlotContents(int slot, ItemStack stack) {
		this.inventory[slot] = stack;
		//this.pouchContainer.onCraftMatrixChanged(this);
	}

	@Override
	public String getInventoryName() {
		return "container.tobaccoPouch";
	}

	@Override
	public boolean hasCustomInventoryName() {
		return false;
	}

	@Override
	public int getInventoryStackLimit() {
		return 16;
	}

	@Override
	public void markDirty() {
	}

	@Override
	public boolean isUseableByPlayer(EntityPlayer player) {
		return true;
	}

	@Override
	public void openInventory() {
	}

	@Override
	public void closeInventory() {
	}

	@Override
	public boolean isItemValidForSlot(int slot, ItemStack stack) {
		return (stack != null ? (stack.getItem() instanceof TBTobacco) : false);
	}

}
