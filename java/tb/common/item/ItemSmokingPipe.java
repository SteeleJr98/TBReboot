package tb.common.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import tb.api.ITobacco;
import tb.common.event.PlayerSmokeEvent;


public class ItemSmokingPipe extends Item {
	
	public int isSilverwood;

	public ItemSmokingPipe(int silverwood) {
		this.isSilverwood = silverwood;
		setFull3D();
		setMaxStackSize(1);
	}


	public ItemStack getTobacco(EntityPlayer p, boolean remove) {
		for (int i = 0; i < p.inventory.getSizeInventory(); i++) {

			ItemStack stk = p.inventory.getStackInSlot(i);
			
			if (stk != null && stk.getItem() != null && stk.getItem() instanceof ItemTobaccoPouch) {
				ItemStack[] tList = ((ItemTobaccoPouch)stk.getItem()).getInventory(stk);
				for (int j = 0; j < tList.length; j++) {
					if (tList[j] != null) {
						if (tList[j].getItem() instanceof ITobacco) {
							if (remove) {
								tList[j].stackSize--;
								if (tList[j].stackSize == 0) {
									tList[j] = null;
								}
								((ItemTobaccoPouch)stk.getItem()).setInventory(stk, tList);
							}
							return tList[j];
						}
					}
				}
			}
			
//			if (stk != null && stk.getItem() != null && stk.getItem() instanceof ITobacco) {
//				return stk;
//			}
		} 
		return null;
	}


	@Override
	public ItemStack onItemRightClick(ItemStack stack, World w, EntityPlayer player) {
		if (getTobacco(player, false) != null)
			player.setItemInUse(stack, getMaxItemUseDuration(stack)); 
		return stack;
	}


	@Override
	public EnumAction getItemUseAction(ItemStack stack) {
		return EnumAction.bow;
	}


	@Override
	public int getMaxItemUseDuration(ItemStack stack) {
		return 64;
	}


	@Override
	public void onUsingTick(ItemStack stack, EntityPlayer player, int count) {
		Vec3 look = player.getLookVec();
		double x = player.posX + look.xCoord / 5.0D;
		double y = player.posY + player.getEyeHeight() + look.yCoord / 5.0D;
		double z = player.posZ + look.zCoord / 5.0D;
		if (count < 32) {
			player.worldObj.spawnParticle(this.isSilverwood == 1 ? "explode" : "smoke", x, y, z, look.xCoord / 10.0D, look.yCoord / 10.0D, look.zCoord / 10.0D);
		}
	}

	@Override
	public ItemStack onEaten(ItemStack stack, World w, EntityPlayer player) {
		if (!w.isRemote) {
			ItemStack tobacco = getTobacco(player, false);
			ITobacco t = ITobacco.class.cast(tobacco.getItem());
			//MessageLogging.sendFromServer("Item Cast to ITobacco");
			t.performTobaccoEffect(player, tobacco.getItemDamage(), this.isSilverwood);
			if (!player.capabilities.isCreativeMode) {
				getTobacco(player, true);
			}
			PlayerSmokeEvent event = new PlayerSmokeEvent(player, tobacco.getItemDamage());
			MinecraftForge.EVENT_BUS.post(event);

		}
		Vec3 look = player.getLookVec();
		for (int j = 0; j < 100; j++) {

			double x = player.posX + look.xCoord / 5.0D;
			double y = player.posY + player.getEyeHeight() + look.yCoord / 5.0D;
			double z = player.posZ + look.zCoord / 5.0D;

			player.worldObj.spawnParticle(this.isSilverwood == 1 ? "explode" : "smoke", x, y, z, look.xCoord / 10.0D, look.yCoord / 10.0D, look.zCoord / 10.0D);
		} 

		return stack;
	}

}


