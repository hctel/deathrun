package be.hctel.renaissance.deathrun.commands.completers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

public class StaffCommandCompleter implements TabCompleter{
	private static List<String> empty = new ArrayList<String>();
	private static List<String> tper = Arrays.asList("DESTINATION", "PLATE");
	
	@Override
	public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
		if(command.getName().equalsIgnoreCase("dms")) {
			List<String> out = new ArrayList<String>();
			if(args.length == 1) {
				if(args[0].toLowerCase().startsWith("r")) out.add("runner");
				else if(args[0].toLowerCase().startsWith("d")) out.add("death");
				else {
					out.add("runner");
					out.add("death");
				}
				return out;
			}
			if(args.length == 2) {
				for(Material M : Material.values()) {
					if(M.toString().startsWith(args[1].toUpperCase())) {
						out.add(M.toString());
					}
				}
				return out;
			}
		}
		else if(command.getName().equalsIgnoreCase("tper")) {
			ArrayList<String> out = new ArrayList<String>(tper);
			if(args.length == 1) {
				if(("DESTINATION").startsWith(args[0].toUpperCase())) 
					out.remove("PLATE");
				if(("PLATE").startsWith(args[0].toUpperCase())) 
					out.remove("DESTINATION");
				return out;
			}
		}
		return empty;
	}

}
