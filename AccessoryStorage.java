package com.example.accessories;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class AccessoryStorage {

    private static final NamespacedKey INIT_KEY = new NamespacedKey("accessories", "initialized");

    private static NamespacedKey keyFor(AccessoryType type) {
        return new NamespacedKey("accessories", "slot_" + type.name().toLowerCase());
    }

    public static void ensureDefaults(Player player) {
        PersistentDataContainer pdc = player.getPersistentDataContainer();
        if (Boolean.TRUE.equals(pdc.get(INIT_KEY, PersistentDataType.BOOLEAN))) return;

        setItem(player, AccessoryType.RING_1, AccessoryItemFactory.rubyGoldRing());
        setItem(player, AccessoryType.NECKLACE, AccessoryItemFactory.emeraldNecklace());
        setItem(player, AccessoryType.BELT, AccessoryItemFactory.leatherBelt());

        pdc.set(INIT_KEY, PersistentDataType.BOOLEAN, true);
    }

    public static ItemStack getItem(Player player, AccessoryType type) {
        byte[] bytes = player.getPersistentDataContainer().get(keyFor(type), PersistentDataType.BYTE_ARRAY);
        if (bytes == null || bytes.length == 0) return null;
        return ItemStack.deserializeBytes(bytes);
    }

    public static void setItem(Player player, AccessoryType type, ItemStack item) {
        PersistentDataContainer pdc = player.getPersistentDataContainer();
        if (item == null || item.getType().isAir()) {
            pdc.remove(keyFor(type));
        } else {
            pdc.set(keyFor(type), PersistentDataType.BYTE_ARRAY, item.serializeAsBytes());
        }
    }
}
