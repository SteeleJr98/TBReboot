package tb.client.gui;

import org.lwjgl.opengl.GL11;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import tb.common.inventory.ContainerCobbleGen;
import tb.common.tile.TileCobbleGen;

public class GuiCobbleGen extends GuiContainer {

	private static final ResourceLocation bgTexture = new ResourceLocation("thaumicbases", "textures/gui/cobbleGen.png");
	private TileCobbleGen tile;
	
	public GuiCobbleGen(InventoryPlayer pInv, World world, int x, int y, int z) {
		super((Container)new ContainerCobbleGen(pInv, (TileCobbleGen) world.getTileEntity(x, y, z)));
		this.tile = (TileCobbleGen) world.getTileEntity(x, y, z);
	}

	@Override
	protected void drawGuiContainerBackgroundLayer(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		this.mc.getTextureManager().bindTexture(bgTexture);
		int k = (this.width - this.xSize) / 2;
		int l = (this.height - this.ySize) / 2;
		this.drawTexturedModalRect(k, l, 0, 0, this.xSize, this.ySize);
	}

}
