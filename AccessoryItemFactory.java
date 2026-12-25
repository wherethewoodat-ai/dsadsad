package com.example.accessories;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public class AccessoryItemFactory {

    public static final NamespacedKey ACCESSORY_TAG_KEY = new NamespacedKey("accessories", "type");

    public static ItemStack createAccessory(Material mat, String name, NamedTextColor color,
                                            String tag, int customModelData, String loreText) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(Component.text(name, color).decoration(TextDecoration.ITALIC, false));
        meta.lore(List.of(
                Component.text(loreText, NamedTextColor.GRAY).decoration(TextDecoration.ITALIC, false),
                Component.text("Slot: " + tag.toUpperCase(), NamedTextColor.DARK_GRAY).decoration(TextDecoration.ITALIC, false)
        ));
        meta.setCustomModelData(customModelData);
        meta.getPersistentDataContainer().set(ACCESSORY_TAG_KEY, PersistentDataType.STRING, tag);
        item.setItemMeta(meta);
        return item;
    }

    public static String getAccessoryTag(ItemStack item) {
        if (item == null || item.getType().isAir() || !item.hasItemMeta()) return null;
        return item.getItemMeta().getPersistentDataContainer()
                .get(ACCESSORY_TAG_KEY, PersistentDataType.STRING);
    }

    public static ItemStack rubyGoldRing() {
        return createAccessory(Material.GOLD_NUGGET, "Ruby Gold Ring", NamedTextColor.GOLD,
                "ring", 2001, "A golden ring set with a red gem.");
    }

    public static ItemStack emeraldNecklace() {
        return createAccessory(Material.EMERALD, "Emerald Pendant Necklace", NamedTextColor.GREEN,
                "necklace", 2002, "An amulet cradling a radiant emerald.");
    }

    public static ItemStack leatherBelt() {
        return createAccessory(Material.LEATHER, "Brown Leather Belt", NamedTextColor.GOLD,
                "belt", 2003, "A sturdy buckled leather belt.");
    }
}
