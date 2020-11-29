package ua.darkphantom1337.replicator;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Chest;
import org.bukkit.block.DoubleChest;
import org.bukkit.block.Dispenser;
import org.bukkit.block.Dropper;
import org.bukkit.block.Sign;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.type.WallSign;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class ReplicatorListener implements Listener {

	private Replicator Plugin = null;

	// detect placing of a new replicator sign and save the inventory of the
	// chest(if allowed)
	@EventHandler(priority = EventPriority.HIGHEST)
	public void onSignChange(SignChangeEvent event) {
		if (event.isCancelled())
			return;
		final Block signBlock = event.getBlock();
		if (event.getLine(0).equalsIgnoreCase("[" + Replicator.Config.SignTag + "]")
				|| event.getLine(0).equals("§1[" + Replicator.Config.SignTag + "]")) {
			Player player = event.getPlayer();
			if (!Replicator.Config.isAuthorized(player, "create")) {
				signBlock.setType(Material.AIR);
				signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
				if (Replicator.Config.ShowErrorsInClient)
					player.sendMessage("§cReplicator: You do not have permission to place this sign.");
				return;
			}
			if (signBlock.getBlockData() instanceof WallSign == false) {
				signBlock.setType(Material.AIR);
				signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
				player.sendMessage("§cЗдесь нельзя установить табличку.");
				return;
			}
			Boolean validSign = false;
			BlockData dt = signBlock.getBlockData();
			signBlock.setType(Material.OAK_WALL_SIGN);
			signBlock.setBlockData(dt);

			Block chest = null;
			if (ReplicatorUtil.isDoubleChest(signBlock.getRelative(BlockFace.WEST))) {
				signBlock.setType(Material.AIR);
				signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
				player.sendMessage("§cЗдесь нельзя установить табличку.");
				return;
			}
			if (ReplicatorUtil.isDoubleChest(signBlock.getRelative(BlockFace.EAST))) {
				signBlock.setType(Material.AIR);
				signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
				player.sendMessage("§cЗдесь нельзя установить табличку.");
				return;
			}
			if (ReplicatorUtil.isDoubleChest(signBlock.getRelative(BlockFace.NORTH))) {
				signBlock.setType(Material.AIR);
				signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
				player.sendMessage("§cЗдесь нельзя установить табличку.");
				return;
			}
			if (ReplicatorUtil.isDoubleChest(signBlock.getRelative(BlockFace.SOUTH))) {
				signBlock.setType(Material.AIR);
				signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
				player.sendMessage("§cЗдесь нельзя установить табличку.");
				return;
			}
			if (ReplicatorUtil.isDoubleChest(signBlock.getRelative(BlockFace.UP))) {
				signBlock.setType(Material.AIR);
				signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
				player.sendMessage("§cЗдесь нельзя установить табличку.");
				return;
			}
			if (ReplicatorUtil.isDoubleChest(signBlock.getRelative(BlockFace.DOWN))) {
				signBlock.setType(Material.AIR);
				signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
				player.sendMessage("§cЗдесь нельзя установить табличку.");
				return;
			}
			if (ReplicatorUtil.isValidChest(signBlock.getRelative(BlockFace.WEST))) {
				validSign = true;
				chest = signBlock.getRelative(BlockFace.WEST);
			} else if (ReplicatorUtil.isValidChest(signBlock.getRelative(BlockFace.EAST))) {
				validSign = true;
				chest = signBlock.getRelative(BlockFace.EAST);
			} else if (ReplicatorUtil.isValidChest(signBlock.getRelative(BlockFace.NORTH))) {
				validSign = true;
				chest = signBlock.getRelative(BlockFace.NORTH);
			} else if (ReplicatorUtil.isValidChest(signBlock.getRelative(BlockFace.SOUTH))) {
				validSign = true;
				chest = signBlock.getRelative(BlockFace.SOUTH);
			} else if (ReplicatorUtil.isValidChest(signBlock.getRelative(BlockFace.UP))) {
				validSign = true;
				chest = signBlock.getRelative(BlockFace.UP);
			} else if (ReplicatorUtil.isValidChest(signBlock.getRelative(BlockFace.DOWN))) {
				validSign = true;
				chest = signBlock.getRelative(BlockFace.DOWN);
			}
			if (chest == null) {
				signBlock.setType(Material.AIR);
				signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
				player.sendMessage("§cЗдесь нельзя установить табличку.");
				return;
			}
			Sign sign1 = ReplicatorUtil.getAttachedSign(chest);
			if (sign1 != null) {
				signBlock.setType(Material.AIR);
				signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
				player.sendMessage("§cЗдесь нельзя установить табличку.");
				return;
			}
			if (chest.getState() instanceof Chest) {
				Chest ch = (Chest) chest.getState();
				if (ch.getInventory().isEmpty()) {
					signBlock.setType(Material.AIR);
					signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
					player.sendMessage("§cНельзя установить табличку [Replicator] на пустой сундук!");
					return;
				}
			}
			if (chest.getState() instanceof Dispenser) {
				Dispenser ch = (Dispenser) chest.getState();
				if (ch.getInventory().isEmpty()) {
					signBlock.setType(Material.AIR);
					signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
					player.sendMessage("§cНельзя установить табличку [Replicator] на пустой Dispenser!");
					return;
				}
			}
			if (chest.getState() instanceof Dropper) {
				Dropper ch = (Dropper) chest.getState();
				if (ch.getInventory().isEmpty()) {
					signBlock.setType(Material.AIR);
					signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
					player.sendMessage("§cНельзя установить табличку [Replicator] на пустой Dropper!");
					return;
				}
			}
			if (validSign) {
				Material material = chest.getType();
				if (material == Material.CHEST)
					Replicator.cfg.saveInventory(((Chest) chest.getState()).getInventory(), chest.getLocation());
				else if (material == Material.DISPENSER)
					Replicator.cfg.saveInventory(((Dispenser) chest.getState()).getInventory(), chest.getLocation());
				else
					Replicator.cfg.saveInventory(((Dropper) chest.getState()).getInventory(), chest.getLocation());
				final Sign sign = (Sign) signBlock.getState();
				final String[] lines = event.getLines();
				Plugin.getServer().getScheduler().scheduleSyncDelayedTask(Plugin, new Runnable() {
					public void run() {
						if (!sign.getLine(0).equals("§1[" + Replicator.Config.SignTag + "]"))
							sign.setLine(0, "§1[" + Replicator.Config.SignTag + "]");
						sign.setLine(1, lines[1]);
						sign.setLine(2, lines[2]);
						sign.setLine(3, lines[3]);
						sign.update(true);
					}
				}, 0);
			} else {
				signBlock.setType(Material.AIR);
				signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), new ItemStack(Material.OAK_SIGN, 1));
				if (Replicator.Config.ShowErrorsInClient)
					player.sendMessage("§cЗдесь нельзя установить табличку.");
				return;
			}

		}

	}

	// detect opening of Replicator inventory and reset it to the stored contents of
	// the chest
	@EventHandler(priority = EventPriority.HIGHEST)
	public void onInventoryOpen(InventoryOpenEvent event) {
		if (event.isCancelled())
			return;
		Object holderObj = event.getInventory().getHolder();
		if (holderObj instanceof Chest || holderObj instanceof DoubleChest || holderObj instanceof Dispenser
				|| holderObj instanceof Dropper && event.getPlayer() instanceof Player) {
			Block chest;
			if (holderObj instanceof Chest)
				chest = ((Chest) holderObj).getBlock();
			else if (holderObj instanceof DoubleChest) {
				chest = ((DoubleChest) holderObj).getWorld().getBlockAt(((DoubleChest) holderObj).getLocation());
				Object st = ((DoubleChest) holderObj).getLeftSide();
				if (st instanceof DoubleChest) {
					Replicator.getPlugin(Replicator.class).getLogger().info("LEFT = TRUE");
				}
			} else if (holderObj instanceof Dispenser)
				chest = ((Dispenser) holderObj).getBlock();
			else
				chest = ((Dropper) holderObj).getBlock();
			Sign sign = ReplicatorUtil.getAttachedSign(chest);
			if (sign != null) {
				Player player = (Player) event.getPlayer();
				if (!Replicator.Config.canAccessReplicator(sign, player)) {
					event.setCancelled(true);
					if (Replicator.Config.ShowErrorsInClient)
						player.sendMessage("§cReplicator: You do not have permission to open this chest.");
					return;
				}
				Location loc = chest.getLocation();
				event.getInventory().clear();
				Inventory inv = Replicator.cfg.loadInventory(loc);
				if (inv != null) {
					for (int i = 0; i < inv.getSize(); i++) {
						if (inv.getItem(i) != null)
							event.getInventory().setItem(i, inv.getItem(i));
					}
				} else {
					event.getPlayer()
							.sendMessage("§cСундук пустой! Пожалуйста, уберите табличку [Replicator] с сундука.");
				}
			}
		}
	}

	@EventHandler(priority = EventPriority.HIGHEST)
	public void onInventoryClose(InventoryCloseEvent event) {
		Object holderObj = event.getInventory().getHolder();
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
			if (sign != null) {
				Location loc = chest.getLocation();
				event.getInventory().clear();
				Inventory inv = Replicator.cfg.loadInventory(loc);
				if (inv != null) {
					for (int i = 0; i < inv.getSize(); i++) {
						if (inv.getItem(i) != null)
							event.getInventory().setItem(i, inv.getItem(i));
					}
				} else {
					event.getPlayer()
							.sendMessage("§cСундук пустой! Пожалуйста, уберите табличку [Replicator] с сундука.");
				}
			}

		}
	}

	/*@EventHandler
	public void onInventoryClick(InventoryClickEvent e) {
		if (e.getClickedInventory() != null) {
			Object holderObj = e.getClickedInventory().getHolder();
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
				if (sign != null) {
					if (!sign.getLine(1).equals("clear")) {
						e.setCancelled(true);
						if (e.getCurrentItem() != null) {
							e.getWhoClicked().getInventory().addItem(e.getCurrentItem());
						}
						/*if (e.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY) {
							e.setCancelled(true);
							e.getWhoClicked().closeInventory();
							e.getWhoClicked()
									.sendMessage("§cПредметы в данный сундук класть нельзя — они могут удалиться!");
							return;
						}
					}
				}
			}
		}
	}*/
	 
	

	@SuppressWarnings("deprecation")
	@EventHandler(priority = EventPriority.HIGHEST)
	public void onBlockBreak(BlockBreakEvent event) {
		if (event.isCancelled())
			return;
		Block block = event.getBlock();
		Material blockMaterial = block.getType();
		Player player = event.getPlayer();
		if (Replicator.wall_signs.contains(blockMaterial) || blockMaterial == Material.LEGACY_SIGN_POST) {
			Sign sign = (Sign) block.getState();
			if (ReplicatorUtil.isReplicatorSign(sign)) {
				if (!Replicator.Config.isAuthorized(player, "destroy")) {
					event.setCancelled(true);
					if (Replicator.Config.ShowErrorsInClient)
						player.sendMessage("§cReplicator: You do not have permission to destroy this sign.");
					return;
				} else {
					Block b = ReplicatorUtil.getAttachedChest(block);
					Location loc = b.getLocation();
					if (b != null) {
						Replicator.cfg.removeInventory(loc);
					}
				}
			}
		} else if (blockMaterial == Material.CHEST || blockMaterial == Material.DISPENSER
				|| blockMaterial == Material.DROPPER) {
			Sign sign = ReplicatorUtil.getAttachedSign(event.getBlock());
			if (sign != null) {
				event.setCancelled(true);
				if (Replicator.Config.ShowErrorsInClient)
					player.sendMessage("§cReplicator: Chest cannot be broken with sign attached.");
				return;
			}
		}

	}

	@SuppressWarnings("deprecation")
	@EventHandler(priority = EventPriority.HIGHEST)
	public void onPlayerInteract(PlayerInteractEvent event) {
		if (event.getAction() != Action.RIGHT_CLICK_BLOCK || event.isCancelled() == true)
			return;
		Block block = event.getClickedBlock();
		Material material = block.getType();
		if (material == Material.CHEST || material == Material.DISPENSER || material == Material.DROPPER) {
			Sign sign = ReplicatorUtil.getAttachedSign(block);
			if (sign != null) {
				Player player = Plugin.getServer().getPlayer(event.getPlayer().getName());

				if (!Replicator.Config.canAccessReplicator(sign, player)) {
					event.setCancelled(true);
					if (Replicator.Config.ShowErrorsInClient)
						player.sendMessage("§cReplicator: You do not have permission to open this chest.");
				}

			}

		}

	}

	ReplicatorListener(Replicator plugin) {
		Plugin = plugin;
	}
}
