/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.replicator;

import java.io.File;
import java.io.IOException;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

public class ConfigFile {

	private FileConfiguration filecfg;
	private Replicator plugin;
	private File file;

	public ConfigFile(Replicator plugin) {
		this.plugin = plugin;
		setupCfgFile();
		if (getCfgFile().isSet("Replicator"))
			saveCfgFile();
		else
			firstFill();
	}

	private void setupCfgFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "items-data.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private FileConfiguration getCfgFile() {
		return filecfg;
	}

	public void saveCfgFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadCfgFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private void firstFill() {
		getCfgFile().set("Replicator", " File: items-data.yml || Author: DarkPhantom1337");
		saveCfgFile();
	}

	public void saveInventory(Inventory inv, Location loc) {
		String name = loc.getWorld().getName() + ";" + loc.getBlockX() + ";" + loc.getBlockY() + ";" + loc.getBlockZ();
		getCfgFile().set(name + ".Size", inv.getSize());
		getCfgFile().set(name + ".Type", inv.getType().name());
		for (int i = 0; i < inv.getSize(); i++) {
			if (inv.getItem(i) != null && !inv.getItem(i).getType().equals(Material.AIR))
				getCfgFile().set(name + "." + i, inv.getItem(i));
		}
		saveCfgFile();
	}

	public void removeInventory(Location loc) {
		String name = loc.getWorld().getName() + ";" + loc.getBlockX() + ";" + loc.getBlockY() + ";" + loc.getBlockZ();
		if (getCfgFile().isSet(name + ".Size"))
			getCfgFile().set(name, null);
		saveCfgFile();
	}

	public Inventory loadInventory(Location loc) {
		String name = loc.getWorld().getName() + ";" + loc.getBlockX() + ";" + loc.getBlockY() + ";" + loc.getBlockZ();
		if (getCfgFile().isSet(name + ".Size")) {
			Inventory inv;
			if (getCfgFile().getString(name + ".Type").equals("CHEST"))
				inv = Bukkit.createInventory(null, getCfgFile().getInt(name + ".Size"));
			else
				inv = Bukkit.createInventory(null, InventoryType.valueOf(getCfgFile().getString(name + ".Type")));
			for (int i = 0; i < getCfgFile().getInt(name + ".Size"); i++) {
				if (getCfgFile().isSet(name + "." + i)) {
					inv.setItem(i, getCfgFile().getItemStack(name + "." + i));
				}
			}
			return inv;
		}
		return null;
	}

}
