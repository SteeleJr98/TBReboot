package tb.common.block;

import java.util.ArrayList;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import tb.common.item.ItemTobaccoMultiSeeds;
import tb.common.item.TBTobacco;
import tb.init.TBBlocks;
import tb.init.TBItems;
import tb.utils.DummySteele;

public class BlockMultiTobacco extends BlockTBPlant {

	public BlockMultiTobacco(int stages, int delay, boolean isCrop) {
		super(stages, delay, isCrop);
	}
	
	public boolean canBlockStay(World w, int x, int y, int z) {
		return (!w.isAirBlock(x, y - 1, z) && canPlaceBlockOn(w.getBlock(x, y - 1, z)));
	}
	
	protected boolean canPlaceBlockOn(Block b) {
		return (b == TBBlocks.dustBlock);
	}

	public ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int metadata, int fortune) {
		ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
		
		if (metadata >= this.growthStages - 1) {
			ret.add(new ItemStack(TBItems.tobacco, 1, world.rand.nextInt(TBTobacco.names.length)));
		}
		else if (this.dropSeed != null) {
			ret.add(this.dropSeed.copy());
		}
		
		return ret;
	}

}
