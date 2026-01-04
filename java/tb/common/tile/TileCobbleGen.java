package tb.common.tile;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import tb.utils.DummySteele;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.visnet.VisNetHandler;
import thaumcraft.common.tiles.TileNodeEnergized;
import thaumcraft.common.tiles.TileVisRelay;

public class TileCobbleGen extends TileVisRelay implements ISidedInventory {

	
	private static final int stoneSlot[] = {0};
	private ItemStack[] inventory = new ItemStack[1];
	private int ticks = 20;
	private float fractionalTicks = 0;
	private int parentTerra = 0;
	
	@Override
	public int getSizeInventory() {
		return this.inventory.length;
	}

	@Override
	public ItemStack getStackInSlot(int slot) {
		return this.inventory[slot];
	}
	
	@Override
	public void updateEntity() {
		super.updateEntity();
		if (!this.worldObj.isRemote) {
			if (this.ticks >= 20) {
				if (VisNetHandler.isNodeValid(this.getParent())) {
					if (this.getParent().get() instanceof TileNodeEnergized) {
						TileNodeEnergized node = (TileNodeEnergized) this.getParent().get();
						this.parentTerra = node.getAspects().getAmount(Aspect.ENTROPY);
					}
					else {
						this.parentTerra = 0;
					}
				}
				else {
					this.parentTerra = 0;
				}
				this.ticks = 0;
			}
			this.ticks++;
			//DummySteele.sendMessageFromServer("parentTerra: " + this.parentTerra);
			if (this.parentTerra > 0) {
				consumeVis(Aspect.ENTROPY, 1);
				
				int toAdd = 0;
				float cobbleRatio = 64 * (this.parentTerra / 640F);
				
				if (this.parentTerra < 10) {
					this.fractionalTicks += cobbleRatio;
					while (this.fractionalTicks > 1.0F) {
						toAdd++;
						this.fractionalTicks -= 1.0F;
					}
				}
				
				else {
					toAdd = Math.round(cobbleRatio);
				}
				
				
				//DummySteele.sendMessageFromServer("cobbleRatio: " + cobbleRatio);
				
				if (this.inventory[0] == null) {
					this.inventory[0] = new ItemStack(Blocks.cobblestone, toAdd);
				}
				else if (this.inventory[0].getItem() == Item.getItemFromBlock(Blocks.cobblestone)) {
					this.inventory[0].stackSize += toAdd;
					if (this.inventory[0].stackSize > 64) {
						this.inventory[0].stackSize = 64;
					}
				}
			}
		}
		
	}

	@Override
	public ItemStack decrStackSize(int slot, int num) {
		if (this.inventory[slot] != null) {



			if (this.inventory[slot].stackSize <= num) {

				ItemStack itemStack = this.inventory[slot];
				this.inventory[slot] = null;
				markDirty();
				this.worldObj.markBlockForUpdate(this.xCoord, this.yCoord, this.zCoord);
				return itemStack;
			} 


			ItemStack itemstack = this.inventory[slot].splitStack(num);

			if (this.inventory[slot].stackSize == 0) {
				this.inventory[slot] = null;
			}

			markDirty();
			this.worldObj.markBlockForUpdate(this.xCoord, this.yCoord, this.zCoord);
			return itemstack;
		} 



		return null;
	}

	@Override
	public ItemStack getStackInSlotOnClosing(int slot) {
		return this.inventory[slot];
	}

	@Override
	public void setInventorySlotContents(int slot, ItemStack stack) {
		this.inventory[slot] = stack;
	}

	@Override
	public String getInventoryName() {
		return "tb.cobbleGen";
	}

	@Override
	public boolean hasCustomInventoryName() {
		return true;
	}

	@Override
	public int getInventoryStackLimit() {
		return 64;
	}

	@Override
	public boolean isUseableByPlayer(EntityPlayer player) {
		return (player.dimension == this.worldObj.provider.dimensionId && this.worldObj.blockExists(this.xCoord, this.yCoord, this.zCoord));
	}

	@Override
	public void openInventory() {
	}

	@Override
	public void closeInventory() {
	}

	@Override
	public boolean isItemValidForSlot(int slot, ItemStack stack) {
		return stack.getItem().equals(Item.getItemFromBlock(Blocks.cobblestone));
	}
	
	public void readFromNBT(NBTTagCompound tag) {
		super.readFromNBT(tag);



		if (tag.hasKey("itm")) {
			this.inventory[0] = ItemStack.loadItemStackFromNBT(tag.getCompoundTag("itm"));
		}
	}

	public void writeToNBT(NBTTagCompound tag) {
		super.writeToNBT(tag);



		if (this.inventory[0] != null) {

			NBTTagCompound t = new NBTTagCompound();
			this.inventory[0].writeToNBT(t);
			tag.setTag("itm", (NBTBase)t);
		} 
	}

	@Override
	public int[] getAccessibleSlotsFromSide(int p_94128_1_) {
		return new int[]{0};
	}

	@Override
	public boolean canInsertItem(int p_102007_1_, ItemStack p_102007_2_, int p_102007_3_) {
		return false;
	}

	@Override
	public boolean canExtractItem(int p_102008_1_, ItemStack p_102008_2_, int p_102008_3_) {
		return true;
	}

}
