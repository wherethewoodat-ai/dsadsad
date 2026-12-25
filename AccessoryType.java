package com.example.accessories;

import org.bukkit.Material;

public enum AccessoryType {
    RING_1("ring", "Ring Slot 1", 9, Material.GRAY_STAINED_GLASS_PANE, 1001),
    RING_2("ring", "Ring Slot 2", 18, Material.GRAY_STAINED_GLASS_PANE, 1001),
    NECKLACE("necklace", "Necklace / Amulet", 27, Material.GRAY_STAINED_GLASS_PANE, 1002),
    BELT("belt", "Belt", 36, Material.GRAY_STAINED_GLASS_PANE, 1003),

    CAPE("cape", "Cape / Cloak", 11, Material.GRAY_STAINED_GLASS_PANE, 1004),
    GLOVES("gloves", "Gloves / Gauntlets", 20, Material.GRAY_STAINED_GLASS_PANE, 1005),
    CHARM("charm", "Charm / Key / Trinket", 29, Material.GRAY_STAINED_GLASS_PANE, 1006),
    BRACELET("bracelet", "Bracelet / Anklet", 38, Material.GRAY_STAINED_GLASS_PANE, 1007);

    private final String tag;
    private final String displayName;
    private final int guiSlot;
    private final Material placeholderMaterial;
    private final int placeholderCmd;

    AccessoryType(String tag, String displayName, int guiSlot, Material placeholderMaterial, int placeholderCmd) {
        this.tag = tag;
        this.displayName = displayName;
        this.guiSlot = guiSlot;
        this.placeholderMaterial = placeholderMaterial;
        this.placeholderCmd = placeholderCmd;
    }

    public String getTag() { return tag; }
    public String getDisplayName() { return displayName; }
    public int getGuiSlot() { return guiSlot; }
    public Material getPlaceholderMaterial() { return placeholderMaterial; }
    public int getPlaceholderCmd() { return placeholderCmd; }

    public static AccessoryType fromSlot(int slot) {
        for (AccessoryType type : values()) {
            if (type.guiSlot == slot) return type;
        }
        return null;
    }
}
