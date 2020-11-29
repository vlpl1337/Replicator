package ua.darkphantom1337.replicator;

import java.util.Arrays;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.block.Dispenser;
import org.bukkit.block.DoubleChest;
import org.bukkit.block.Dropper;
import org.bukkit.block.Sign;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockDispenseEvent;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.plugin.java.JavaPlugin;

public class Replicator extends JavaPlugin implements Listener {

	public static ReplicatorConfig Config;
	public static ConfigFile cfg;
	private ReplicatorListener replicatorListener;
	public static List<Material> signs = Arrays.asList(
			new Material[] { Material.OAK_SIGN, Material.ACACIA_SIGN, Material.BIRCH_SIGN, Material.CRIMSON_SIGN,
					Material.DARK_OAK_SIGN, Material.JUNGLE_SIGN, Material.SPRUCE_SIGN, Material.WARPED_SIGN });
	public static List<Material> wall_signs = Arrays
			.asList(new Material[] { Material.OAK_WALL_SIGN, Material.ACACIA_WALL_SIGN, Material.BIRCH_WALL_SIGN,
					Material.CRIMSON_WALL_SIGN, Material.DARK_OAK_WALL_SIGN, Material.JUNGLE_WALL_SIGN,
					Material.SPRUCE_WALL_SIGN, Material.WARPED_WALL_SIGN });

	public void onEnable() {
		Config = new ReplicatorConfig(this);
		cfg = new ConfigFile(this);
		replicatorListener = new ReplicatorListener(this);
		getServer().getPluginManager().registerEvents(replicatorListener, this);
		Bukkit.getPluginManager().registerEvents(this, this);
		Bukkit.getConsoleSender()
				.sendMessage("§a[§eReplicator§a] §f-> §aPlugin succesfully enabled! // by Darkphantom1337, 2020");
	}

	public void onDisable() {
		Bukkit.getConsoleSender()
				.sendMessage("§c[§eReplicator§c] §f-> §cPlugin succesfully disabled! // by Darkphantom1337, 2020");
	}

	@EventHandler
	public void onBlockDispense(BlockDispenseEvent event) {
		Block block = event.getBlock();
		Sign sign = ReplicatorUtil.getAttachedSign(block);
		if (sign != null) {
			Location loc = block.getLocation();
			Object holderObj = block.getState();
			Inventory inv;
			if (holderObj instanceof Dispenser)
				inv = ((Dispenser) holderObj).getInventory();
			else
				inv = ((Dropper) holderObj).getInventory();
			inv.clear();
			Inventory finv = Replicator.cfg.loadInventory(loc);
			this.getServer().getScheduler().scheduleSyncDelayedTask(this, new Runnable() {
				public void run() {
					for (Integer i = 0; i < finv.getSize(); i++)
						if (finv.getItem(i) != null)
							inv.setItem(i, finv.getItem(i));
				}
			}, 3);
		}
	}

	@EventHandler
	public void onMoveItem(InventoryClickEvent e) {
		if (e.getInventory() != null && e.getClickedInventory() != null) {
			Object holderObj = e.getInventory().getHolder();
			if (holderObj instanceof Chest || holderObj instanceof DoubleChest || holderObj instanceof Dispenser
					|| holderObj instanceof Dropper) {
				Block chest;
				if (holderObj instanceof Chest)
					chest = ((Chest) holderObj).getBlock();
				else if (holderObj instanceof DoubleChest) {
					chest = ((DoubleChest) holderObj).getWorld().getBlockAt(((DoubleChest) holderObj).getLocation());
				} else if (holderObj instanceof Dispenser)
					chest = ((Dispenser) holderObj).getBlock();
				else
					chest = ((Dropper) holderObj).getBlock();
				Sign sign = ReplicatorUtil.getAttachedSign(chest);
				if (e.getInventory().getType() == InventoryType.CHEST
						&& e.getClickedInventory().getType() == InventoryType.CHEST
						&& (e.getCursor() != null || e.getCursor().getType() != Material.AIR)
						&& ((e.getAction() == InventoryAction.PLACE_ALL || e.getAction() == InventoryAction.PLACE_SOME
								|| e.getAction() == InventoryAction.PLACE_ONE))) {
					if (sign != null && !sign.getLine(1).equals("clear")) {
						e.setCancelled(true);
						e.getWhoClicked().closeInventory();
						e.getWhoClicked()
								.sendMessage("§cÏðåäìåòû â äàííûé ñóíäóê êëàñòü íåëüçÿ — îíè ìîãóò óäàëèòüñÿ!");
						return;
					}
				}
				if (sign != null) {
					if (e.getInventory().getType() == InventoryType.CHEST
							&& e.getClickedInventory().getType() == InventoryType.PLAYER
							&& e.getAction() != InventoryAction.PLACE_ALL && e.getAction() != InventoryAction.PLACE_SOME
							&& e.getAction() != InventoryAction.PLACE_ONE && e.getAction() != InventoryAction.PICKUP_ALL
							&& e.getAction() != InventoryAction.PICKUP_HALF
							&& e.getAction() != InventoryAction.PICKUP_ONE
							&& e.getAction() != InventoryAction.PICKUP_SOME) {
						if (!sign.getLine(1).equals("clear")) {
							e.setCancelled(true);
						}
					}
				}
			}
		}
	}

}
