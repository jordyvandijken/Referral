package Me.Teenaapje.Referral.Commands;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;

import Me.Teenaapje.Referral.ReferralCore;

public class CommandManager implements CommandExecutor, TabExecutor {
	ReferralCore core = ReferralCore.core;
	
	String defaultcommand = "ref";
	
	private RefPlayer mainCommand;
	private List<CommandBase> commands;
	
	public CommandManager() {
		core.getCommand(defaultcommand).setExecutor(this);
		
		commands = new ArrayList<CommandBase>();
		
		// initialize commands
		// the main command
		mainCommand = new RefPlayer();
		// all other commands
		commands.add(new RefCount());
		commands.add(new RefTop());
		commands.add(new RefAdmin());
		commands.add(new RefAccept());
		commands.add(new RefReject());
		commands.add(new RefHelp());
		commands.add(new RefReload());
		
	}
	
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (args.length >= 1) {
			// go through all command
			for (CommandBase commandBase : commands) {
				if (commandBase.command.compareToIgnoreCase(args[0]) == 0 && commandBase.CanUse(sender, true)) {
					commandBase.onCommand(sender, cmd, label, args);
					return true;
				}
			}
		}
		if (mainCommand.CanUse(sender, true)) {
			mainCommand.onCommand(sender, cmd, label, args);
		}
		return true;
	}
	
	public List<String> onTabComplete(CommandSender sender, Command cmd, String commandLabel, String[] args) {
		// make a list
    	ArrayList<String> availableCommands = new ArrayList<String>();
		String partial = args.length == 0 ? "" : args[args.length - 1].toLowerCase();
    	
    	// go through commands
		for (CommandBase commandBase : commands) {
			if (commandBase.CanUse(sender, false)) {
				// if args fits command
				if (args.length <= 1 && commandBase.command.toLowerCase().contains(partial)) {
					availableCommands.add(commandBase.command);
				// if args[0] == command and args [1] fits subcommand
				} else if (args.length == 2 && commandBase.command.compareToIgnoreCase(args[0]) == 0) {
					for (int i = 0; i < commandBase.subCommands.length; i++) {
						if (commandBase.subCommands[i].toLowerCase().contains(partial)) {
							availableCommands.add(commandBase.subCommands[i]);
						}
					}
				}
			}
		}
		
    	// return player names if there are no options
    	if (availableCommands.isEmpty() || args.length < 1) {
    		for (Player p : core.getServer().getOnlinePlayers()) {
				if (p.getName().toString().toLowerCase().contains(partial)) {
        			availableCommands.add(p.getName());
        		}
			}
		}
    	
    	return availableCommands;
    }
}
