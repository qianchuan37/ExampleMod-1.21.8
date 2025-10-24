package net.qianchuan.examplemod.item;

import com.google.common.collect.Maps;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.Map;

public interface ExampleArmorMaterials extends ArmorMaterials {
    ArmorMaterial LIMONITE = new ArmorMaterial(19, makeDefense(2, 6, 7, 2, 6), 10, SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, EquipmentAssets.LEATHER);
    ArmorMaterial JADE = new ArmorMaterial(29, makeDefense(3, 6, 7, 3, 8), 12, SoundEvents.ARMOR_EQUIP_LEATHER, 1.0F, 0.03F, ItemTags.REPAIRS_LEATHER_ARMOR, EquipmentAssets.LEATHER);
    ArmorMaterial AMETHYST = new ArmorMaterial(31, makeDefense(3, 6, 8, 3, 10), 15, SoundEvents.ARMOR_EQUIP_LEATHER, 1.5F, 0.06F, ItemTags.REPAIRS_LEATHER_ARMOR, EquipmentAssets.LEATHER);
    ArmorMaterial RUBY = new ArmorMaterial(41, makeDefense(3, 6, 9, 3, 12), 18, SoundEvents.ARMOR_EQUIP_LEATHER, 3.5F, 0.15F, ItemTags.REPAIRS_LEATHER_ARMOR, EquipmentAssets.LEATHER);
    ArmorMaterial SAPPHIRE = new ArmorMaterial(43, makeDefense(3, 7, 9, 3, 13), 30, SoundEvents.ARMOR_EQUIP_LEATHER, 4.0F, 0.2F, ItemTags.REPAIRS_LEATHER_ARMOR, EquipmentAssets.LEATHER);
    
    static Map<ArmorType, Integer> makeDefense(int boots, int leggings, int chestplate, int helmet, int body) {
        return Maps.newEnumMap(Map.of(ArmorType.BOOTS, boots, ArmorType.LEGGINGS, leggings, ArmorType.CHESTPLATE, chestplate, ArmorType.HELMET, helmet, ArmorType.BODY, body));
    }
}
