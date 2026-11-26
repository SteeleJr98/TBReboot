package tb.utils.commands;

import net.minecraft.block.Block;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

public class CommandFillBlock extends CommandBase {

	@Override
	public String getCommandName() {
		return "TBFillBlock";
	}

	@Override
	public String getCommandUsage(ICommandSender sender) {
		return "/" + getCommandName() + " x y z x y z [block]";
	}

	@Override
	public void processCommand(ICommandSender sender, String[] args) {
		if (args.length != 7) {
			sender.addChatMessage(new ChatComponentText("nope... " + getCommandUsage(sender)));
			return;
		}
		int x = Integer.valueOf(args[0]);
		int y = Integer.valueOf(args[1]);
		int z = Integer.valueOf(args[2]);
		int x2 = Integer.valueOf(args[3]);
		int y2 = Integer.valueOf(args[4]);
		int z2 = Integer.valueOf(args[5]);
		
		Block tempBlock = Block.getBlockFromName(args[6]);
		
		if (Math.abs(x - x2) <= 50) {
			if (Math.abs(y - y2) <= 50) {
				if (Math.abs(z - z2) <= 50) {
					for (int sX = Math.min(x, x2); sX <= Math.max(x, x2); sX++) {
						for (int sY = Math.min(y, y2); sY <= Math.max(y, y2); sY++) {
							for (int sZ = Math.min(z, z2); sZ <= Math.max(z, z2); sZ++) {
								sender.getEntityWorld().setBlock(sX, sY, sZ, tempBlock);
							}
						}
					}
				}
			}
		}
	}

}
