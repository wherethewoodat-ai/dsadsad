package com.example.accessories;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public class AccessoriesPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new AccessoriesGUI(), this);
        getLogger().info("AccessoriesPlugin enabled for Paper 1.21.4!");
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command,
                             @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        if (command.getName().equalsIgnoreCase("accessories")) {
            AccessoriesGUI.open(player);
            return true;
        }

        if (command.getName().equalsIgnoreCase("giveaccessory")) {
            if (args.length < 1) {
                player.sendMessage(Component.text("Usage: /giveaccessory <ring|necklace|belt|cape|gloves|charm|bracelet>", NamedTextColor.YELLOW));
                return true;
            }
            switch (args[0].toLowerCase()) {
                case "ring" -> player.getInventory().addItem(AccessoryItemFactory.rubyGoldRing());
                case "necklace" -> player.getInventory().addItem(AccessoryItemFactory.emeraldNecklace());
                case "belt" -> player.getInventory().addItem(AccessoryItemFactory.leatherBelt());
                case "cape" -> player.getInventory().addItem(AccessoryItemFactory.createAccessory(
                        Material.BANNER, "Traveler's Cloak", NamedTextColor.GRAY, "cape", 2004, "A lightweight cloak."));
                case "gloves" -> player.getInventory().addItem(AccessoryItemFactory.createAccessory(
                        Material.RABBIT_HIDE, "Iron Gauntlets", NamedTextColor.WHITE, "gloves", 2005, "Sturdy hand protection."));
                case "charm" -> player.getInventory().addItem(AccessoryItemFactory.createAccessory(
                        Material.TRIPWIRE_HOOK, "Lucky Charm", NamedTextColor.AQUA, "charm", 2006, "A tiny gleaming trinket."));
                case "bracelet" -> player.getInventory().addItem(AccessoryItemFactory.createAccessory(
                        Material.STRING, "Silver Bracelet", NamedTextColor.GRAY, "bracelet", 2007, "A thin metallic band."));
                default -> player.sendMessage(Component.text("Unknown accessory type.", NamedTextColor.RED));
            }
            return true;
        }

        return false;
    }
}
