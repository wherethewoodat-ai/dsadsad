package com.example.accessories;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;

public class AccessoriesGUI implements Listener {

    public static class Holder implements InventoryHolder {
        private Inventory inventory;
        @Override public @NotNull Inventory getInventory() { return inventory; }
        public void setInventory(Inventory inventory) { this.inventory = inventory; }
    }

    public static void open(Player player) {
        AccessoryStorage.ensureDefaults(player);

        Holder holder = new Holder();
        Inventory inv = Bukkit.createInventory(holder, 54,
                Component.text("ACCESSORIES", NamedTextColor.GOLD, TextDecoration.BOLD));
        holder.setInventory(inv);

        ItemStack filler = createSimpleItem(Material.BLACK_STAINED_GLASS_PANE, " ", 0);
        for (int i = 0; i < 54; i++) {
            inv.setItem(i, filler);
        }

        inv.setItem(5, createSimpleItem(Material.CHEST, "Storage", 3001));
        inv.setItem(6, createSimpleItem(Material.GOLD_INGOT, "Accessories", 3002));
        inv.setItem(7, createSimpleItem(Material.BOOK, "Stats", 3003));
        inv.setItem(8, createSimpleItem(Material.BARRIER, "Close", 3004));

        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta skullMeta = (SkullMeta) head.getItemMeta();
        skullMeta.setOwningPlayer(player);
        skullMeta.displayName(Component.text(player.getName(), NamedTextColor.YELLOW)
                .decoration(TextDecoration.ITALIC, false));
        head.setItemMeta(skullMeta);
        inv.setItem(22, head);

        for (AccessoryType type : AccessoryType.values()) {
            ItemStack equipped = AccessoryStorage.getItem(player, type);
            if (equipped != null) {
                inv.setItem(type.getGuiSlot(), equipped);
            } else {
                inv.setItem(type.getGuiSlot(), createPlaceholder(type));
            }
        }

        player.openInventory(inv);
    }

    private static ItemStack createPlaceholder(AccessoryType type) {
        return createSimpleItem(
                type.getPlaceholderMaterial(),
                "Empty " + type.getDisplayName(),
                type.getPlaceholderCmd()
        );
    }

    private static ItemStack createSimpleItem(Material mat, String name, int cmd) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(Component.text(name, NamedTextColor.GRAY).decoration(TextDecoration.ITALIC, false));
        if (cmd > 0) meta.setCustomModelData(cmd);
        item.setItemMeta(meta);
        return item;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof Holder)) return;
        if (!(event.getWhoClicked() instanceof Player player)) return;

        int rawSlot = event.getRawSlot();

        if (rawSlot >= event.getInventory().getSize()) {
            if (event.isShiftClick()) event.setCancelled(true);
            return;
        }

        event.setCancelled(true);

        if (rawSlot == 8) {
            player.closeInventory();
            return;
        }

        AccessoryType type = AccessoryType.fromSlot(rawSlot);
        if (type == null) return;

        ItemStack cursor = event.getCursor();
        ItemStack currentEquipped = AccessoryStorage.getItem(player, type);

        if (cursor == null || cursor.getType().isAir()) {
            if (currentEquipped != null) {
                event.getView().setCursor(currentEquipped);
                AccessoryStorage.setItem(player, type, null);
                event.getInventory().setItem(rawSlot, createPlaceholder(type));
                player.playSound(player.getLocation(), Sound.ITEM_ARMOR_EQUIP_GENERIC, 0.8f, 1.2f);
            }
            return;
        }

        String tag = AccessoryItemFactory.getAccessoryTag(cursor);
        if (tag == null || !tag.equalsIgnoreCase(type.getTag())) {
            player.sendMessage(Component.text("That item does not fit in the " + type.getDisplayName() + " slot!", NamedTextColor.RED));
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 0.7f, 1.0f);
            return;
        }

        AccessoryStorage.setItem(player, type, cursor.clone());
        event.getInventory().setItem(rawSlot, cursor.clone());
        event.getView().setCursor(currentEquipped);
        player.playSound(player.getLocation(), Sound.ITEM_ARMOR_EQUIP_GOLD, 0.8f, 1.1f);
    }
}
