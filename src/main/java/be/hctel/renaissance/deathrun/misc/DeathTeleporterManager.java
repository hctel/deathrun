package be.hctel.renaissance.deathrun.misc;

import java.util.HashMap;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.json.JSONArray;
import org.json.JSONObject;

import be.hctel.api.Utils;

public class DeathTeleporterManager {
	HashMap<Block, DeathTeleporter> teleportersPerBlock = new HashMap<Block, DeathTeleporter>();
	HashMap<Player, DeathTeleporter> wipDeathTeleporters = new HashMap<Player, DeathTeleporter>();
	
	public void loadFromJsonArray(JSONArray teleportersJson) {
		for(Object O : teleportersJson) {
			if(O instanceof JSONObject) {
				JSONObject J = (JSONObject) O;
				if(J.has("teleporter") && J.has("destination")) {
					DeathTeleporter P = new DeathTeleporter(Utils.jsonToLocation(J.getJSONObject("teleporter")).getBlock(), Utils.jsonToLocation(J.getJSONObject("destination")));
					teleportersPerBlock.put(P.getTeleporterBlock(), P);
				}
			}
		}
	}
	
	public boolean teleport(Player player, Block teleporterBlock) {
		if(teleportersPerBlock.containsKey(teleporterBlock)) {
			player.teleport(teleportersPerBlock.get(teleporterBlock).getDestination());
			return true;	
		}
		return false;
	}
	
	public JSONArray getJsonArray() {
		JSONArray out = new JSONArray();
		for(DeathTeleporter T : teleportersPerBlock.values()) {
			JSONObject O = new JSONObject();
			O.put("teleporter", Utils.locationToJson(T.getTeleporterBlock().getLocation()));
			O.put("destination", Utils.locationToJson(T.getDestination()));
			out.put(O);
		}
		return out;
	}
	
	public boolean newTeleporter(Player player, Block teleporterBlock) {
		if(wipDeathTeleporters.containsKey(player)) {
			player.sendMessage("§bAdded Block to the current Teleporter");
			DeathTeleporter tper = wipDeathTeleporters.get(player).setTeleporterBlock(teleporterBlock);
			if(tper.getDestination() != null) {
				teleportersPerBlock.put(tper.getTeleporterBlock(), tper);
				wipDeathTeleporters.remove(player);
				player.sendMessage("§aSaved the current Teleporter");
				return true;
			}
		} else {
			wipDeathTeleporters.put(player, new DeathTeleporter(teleporterBlock, null));
			player.sendMessage("§eCreated a new Teleporter with Block");
		}
		return false;
	}
	
	public boolean newTeleporter(Player player, Location targetLocation) {
		if(wipDeathTeleporters.containsKey(player)) {
			player.sendMessage("§bAdded Location to the current Teleporter");
			DeathTeleporter tper = wipDeathTeleporters.get(player).setDestination(targetLocation);
			if(tper.getTeleporterBlock() != null) {
				teleportersPerBlock.put(tper.getTeleporterBlock(), tper);
				wipDeathTeleporters.remove(player);
				player.sendMessage("§aSaved the current Teleporter");
				return true;
			}
		} else {
			wipDeathTeleporters.put(player, new DeathTeleporter(null, targetLocation));
			player.sendMessage("§eCreated a new Teleporter with Location");
		}
		return false;
	}
	
	private class DeathTeleporter {
		private Block teleporterBlock;
		private Location destination;
		
		public DeathTeleporter(Block teleporterBlock, Location destination) {
			this.teleporterBlock = teleporterBlock;
			this.destination = destination;
		}
		
		public Block getTeleporterBlock() {
			return teleporterBlock;
		}
		
		public Location getDestination() {
			return destination;
		}
		
		public DeathTeleporter setTeleporterBlock(Block teleporterBlock) {
			this.teleporterBlock = teleporterBlock;
			return this;
		}
		
		public DeathTeleporter setDestination(Location destination) {
			this.destination = destination;
			return this;
		}
	}
}
