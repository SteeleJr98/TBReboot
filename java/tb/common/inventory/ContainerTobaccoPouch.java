package tb.common.inventory;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import tb.common.item.ItemTobaccoPouch;
import tb.common.item.TBTobacco;

public class ContainerTobaccoPouch extends Container {

	private World worldObj;
	private int x;
	private int y;
	private int z;
	private int blockedSlot;
	public IInventory inv = new InventoryTobaccoPouch(this);
	ItemStack pouchStack = null;
	EntityPlayer player = null;
	
	public ContainerTobaccoPouch(InventoryPlayer playerInventory, World world, int x, int y, int z) {
		this.worldObj = world;
		this.x = x;
		this.y = y;
		this.z = z;
		this.player = playerInventory.player;
		this.pouchStack = playerInventory.getCurrentItem();
		this.blockedSlot = playerInventory.currentItem + 33;

		
		addSlotToContainer(new TobaccoSlot(this.inv, 0, 62, 82));
		addSlotToContainer(new TobaccoSlot(this.inv, 1, 80, 82));
		addSlotToContainer(new TobaccoSlot(this.inv, 2, 98, 82));
		addSlotToContainer(new TobaccoSlot(this.inv, 3, 62, 100));
		addSlotToContainer(new TobaccoSlot(this.inv, 4, 80, 100));
		addSlotToContainer(new TobaccoSlot(this.inv, 5, 98, 100));
		
		int i;
		for (i = 0; i < 3; i++) {
			for (int j = 0; j < 9; j++)
				addSlotToContainer(new Slot((IInventory)playerInventory, j + i * 9 + 9, 8 + j * 18, 151 + i * 18)); 
		} 
		for (i = 0; i < 9; i++) {
			addSlotToContainer(new Slot((IInventory)playerInventory, i, 8 + i * 18, 209));
		}
		
		if (!world.isRemote) {
			try {
//				ItemStack[] loadingStack = new ItemStack[this.inv.getSizeInventory()];
//				if (this.pouchStack.hasTagCompound()) {
//					NBTTagList nbtInvList = this.pouchStack.stackTagCompound.getTagList("Inventory", 10);
//					for (int s = 0; s < nbtInvList.tagCount(); s++) {
//						NBTTagCompound tempCompound = nbtInvList.getCompoundTagAt(s);
//						int compountSlot = tempCompound.getByte("Slot");
//						this.inv.setInventorySlotContents(compountSlot, ItemStack.loadItemStackFromNBT(tempCompound));
//					}
//				}
				((InventoryTobaccoPouch)this.inv).inventory = ((ItemTobaccoPouch)this.pouchStack.getItem()).getInventory(this.pouchStack);
			} catch (Exception e) {}
		}
		
		onCraftMatrixChanged(this.inv);
		
	}
	
//	public ItemStack slotClick(int par1, int par2, int par3, EntityPlayer par4EntityPlayer) {
//		if (par1 == this.blockedSlot) {
//			return null;
//		}
//		InventoryPlayer inventoryplayer = par4EntityPlayer.inventory;
//		if (par1 != 0 || this.inv.isItemValidForSlot(par1, inventoryplayer.getItemStack()) || (par1 == 0 && inventoryplayer.getItemStack() == null)) {
//			return super.slotClick(par1, par2, par3, par4EntityPlayer);
//		}
//		return null;
//	}
	
	public void onContainerClosed(EntityPlayer player) {
		if (!this.worldObj.isRemote) {
//			NBTTagList nList = new NBTTagList();
//			
//			int invSize = this.inv.getSizeInventory();
//			
//			for (int s = 0; s < invSize; s++) {
//				if (this.inv.getStackInSlot(s) != null) {
//					NBTTagCompound tempStackCompound = new NBTTagCompound();
//					tempStackCompound.setByte("Slot", (byte)s);
//					this.inv.getStackInSlot(s).writeToNBT(tempStackCompound);
//					nList.appendTag(tempStackCompound);
//				}
//				
//				
//			}
//			this.pouchStack.setTagInfo("Inventory", nList);
			
			((ItemTobaccoPouch)this.pouchStack.getItem()).setInventory(pouchStack, ((InventoryTobaccoPouch)this.inv).inventory);
			
			if (this.player.getHeldItem() != null && this.player.getHeldItem().isItemEqual(this.pouchStack)) {
				this.player.setCurrentItemOrArmor(0, this.pouchStack);
			}
			this.player.inventory.markDirty();
		}
	}
	
	
	public ItemStack transferStackInSlot(EntityPlayer player, int index) {
		if (index == this.blockedSlot) {
			return null;
		}
		ItemStack stack = null;
		Slot slot = (Slot) this.inventorySlots.get(index);
		
		if (slot != null && slot.getHasStack()) {
			ItemStack stackCopy = slot.getStack();
			stack = stackCopy.copy();
			
			if (index < this.inv.getSizeInventory()) {
				if (!this.mergeItemStack(stackCopy, this.inv.getSizeInventory(), this.inventorySlots.size(), true)) {
					return null;
				}
			}
			else {
				if (!this.mergeItemStack(stackCopy, 0, this.inv.getSizeInventory(), false)) {
					return null;
				}
			}
			
			if (stackCopy.stackSize == 0) {
				slot.putStack((ItemStack)null);
			}
			else {
				slot.onSlotChanged();
			}
			
			if (stackCopy.stackSize == stack.stackSize) {
				return null;
			}
			
			slot.onPickupFromSlot(player, stackCopy);
			
		}
		
		return stack;
	}
	
//	public ItemStack transferStackInSlot(EntityPlayer par1EntityPlayer, int slot) {
//		if (slot == this.blockedSlot) {
//			return null;
//		}
//		ItemStack stack = null;
//		Slot slotObject = (Slot) this.inventorySlots.get(slot);
//
//		if (slotObject != null && slotObject.getHasStack()) {
//
//			ItemStack stackInSlot = slotObject.getStack();
//			stack = stackInSlot.copy();
//
//			if (slot < 6) {
//
//				if (!this.inv.isItemValidForSlot(slot, stackInSlot) || !mergeItemStack(stackInSlot, 6, this.inventorySlots.size(), true)) {
//					return null;
//				}
//			}
//			else if (!this.inv.isItemValidForSlot(slot, stackInSlot) || !mergeItemStack(stackInSlot, 0, 6, false)) {
//				return null;
//			} 
//			if (stackInSlot.stackSize == 0) {
//				slotObject.putStack(null);
//			}
//			else {
//				slotObject.onSlotChanged();
//			}
//			if (stackInSlot.stackSize == stack.stackSize) {
//				return null;
//			}
//		} 
//		return stack;
//	}
	
	
	@Override
	protected boolean mergeItemStack(ItemStack stack, int startIndex, int endIndex, boolean reverseDirection) {
	    boolean flag = false;
	    int k = reverseDirection ? endIndex - 1 : startIndex;

	    if (stack.isStackable()) {
	        while (stack.stackSize > 0 && (!reverseDirection && k < endIndex || reverseDirection && k >= startIndex)) {
	            Slot slot = (Slot) this.inventorySlots.get(k);
	            ItemStack itemstack1 = slot.getStack();
	            // Respect the slot's stack limit alongside the item's max stack size
	            int maxLimit = Math.min(stack.getMaxStackSize(), slot.getSlotStackLimit());

	            if (itemstack1 != null && itemstack1.getItem() == stack.getItem() 
	                && (!stack.getHasSubtypes() || stack.getItemDamage() == itemstack1.getItemDamage()) 
	                && ItemStack.areItemStackTagsEqual(stack, itemstack1)) {
	                
	                int l = itemstack1.stackSize + stack.stackSize;
	                if (l <= maxLimit) {
	                    stack.stackSize = 0;
	                    itemstack1.stackSize = l;
	                    slot.onSlotChanged();
	                    flag = true;
	                } else if (itemstack1.stackSize < maxLimit) {
	                    stack.stackSize -= maxLimit - itemstack1.stackSize;
	                    itemstack1.stackSize = maxLimit;
	                    slot.onSlotChanged();
	                    flag = true;
	                }
	            }
	            k += reverseDirection ? -1 : 1;
	        }
	    }

	    if (stack.stackSize > 0) {
	        k = reverseDirection ? endIndex - 1 : startIndex;
	        while (!reverseDirection && k < endIndex || reverseDirection && k >= startIndex) {
	            Slot slot = (Slot) this.inventorySlots.get(k);
	            ItemStack itemstack1 = slot.getStack();
	            int maxLimit = Math.min(stack.getMaxStackSize(), slot.getSlotStackLimit());

	            if (itemstack1 == null && slot.isItemValid(stack)) {
	                if (stack.stackSize <= maxLimit) {
	                    slot.putStack(stack.copy());
	                    slot.onSlotChanged();
	                    stack.stackSize = 0;
	                    flag = true;
	                    break;
	                } else {
	                    ItemStack splitStack = stack.splitStack(maxLimit);
	                    slot.putStack(splitStack);
	                    slot.onSlotChanged();
	                    flag = true;
	                }
	            }
	            k += reverseDirection ? -1 : 1;
	        }
	    }

	    return flag;
	}
	
//	@Override
//	protected boolean mergeItemStack(ItemStack stack, int start, int end, boolean reverse) {
//		boolean flag
//	}
	
	
//	protected boolean mergeItemStack(ItemStack par1ItemStack, int par2, int par3, boolean par4, int limit) {
//		boolean var5 = false;
//		int var6 = par2;
//
//		if (par4) {
//			var6 = par3 - 1;
//		}
//
//		if (par1ItemStack.isStackable()) {
//			while (par1ItemStack.stackSize > 0 && ((!par4 && var6 < par3) || (par4 && var6 >= par2))) {
//
//				Slot var7 = (Slot) this.inventorySlots.get(var6);
//				ItemStack var8 = var7.getStack();
//
//				if (var8 != null && var8.getItem() == par1ItemStack.getItem() && (!par1ItemStack.getHasSubtypes() || par1ItemStack.getItemDamage() == var8.getItemDamage()) && ItemStack.areItemStackTagsEqual(par1ItemStack, var8)) {
//
//					int var9 = var8.stackSize + par1ItemStack.stackSize;
//
//					if (var9 <= Math.min(par1ItemStack.getMaxStackSize(), limit)) {
//
//						par1ItemStack.stackSize = 0;
//						var8.stackSize = var9;
//						var7.onSlotChanged();
//						var5 = true;
//					}
//					else if (var8.stackSize < Math.min(par1ItemStack.getMaxStackSize(), limit)) {
//
//						par1ItemStack.stackSize -= Math.min(par1ItemStack.getMaxStackSize(), limit) - var8.stackSize;
//						var8.stackSize = Math.min(par1ItemStack.getMaxStackSize(), limit);
//						var7.onSlotChanged();
//						var5 = true;
//					} 
//				} 
//				if (par4) {
//
//					var6--;
//
//					continue;
//				} 
//				var6++;
//			} 
//		}
//
//
//		if (par1ItemStack.stackSize > 0) {
//
//			if (par4) {
//				var6 = par3 - 1;
//			}
//			else {
//				var6 = par2;
//			} 
//			while ((!par4 && var6 < par3) || (par4 && var6 >= par2)) {
//
//				Slot var7 = (Slot) this.inventorySlots.get(var6);
//				ItemStack var8 = var7.getStack();
//
//				if (var8 == null) {
//
//					ItemStack res = par1ItemStack.copy();
//					res.stackSize = Math.min(res.stackSize, limit);
//					var7.putStack(res);
//					var7.onSlotChanged();
//					par1ItemStack.stackSize -= res.stackSize;
//					var5 = true;
//
//					break;
//				} 
//				if (par4) {
//					var6--; continue;
//				} 
//				var6++;
//			} 
//		} 
//		return var5;
//	}
	
	@Override
	public boolean canInteractWith(EntityPlayer player) {
		return true;
	}

	public void putStackInSlot(int slot, ItemStack stk) {
		if (this.inv.isItemValidForSlot(slot, stk)) {
			super.putStackInSlot(slot, stk);
		}
	}
	
	@Override
	public ItemStack slotClick(int a, int b, int c, EntityPlayer player) {
		if (a == this.blockedSlot) {
			return null;
		}
		else {
			return super.slotClick(a, b, c, player);
		}
	}

	private class TobaccoSlot extends Slot {

		public TobaccoSlot(IInventory inv, int id, int x, int y) {
			super(inv, id, x, y);
		}
		
		@Override
		public boolean isItemValid(ItemStack stack) {
			return (stack != null && stack.getItem() instanceof TBTobacco);
		}
		
		@Override
		public int getSlotStackLimit() {
			return this.inventory.getInventoryStackLimit();
		}
		
	}


}
