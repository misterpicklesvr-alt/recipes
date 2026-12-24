package me.dusk;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.ShapelessRecipe;
import org.bukkit.plugin.java.JavaPlugin;

public class DuskRecipes extends JavaPlugin {
    @Override
    public void onEnable() {
        column("breeze_rod", Material.BREEZE_ROD, Material.FEATHER);
        column("blaze_rod", Material.BLAZE_ROD, Material.GOLD_NUGGET);

        ShapelessRecipe wart = new ShapelessRecipe(
                new NamespacedKey(this, "nether_wart"), new ItemStack(Material.NETHER_WART, 4));
        wart.addIngredient(Material.WHEAT_SEEDS);
        wart.addIngredient(Material.REDSTONE);
        Bukkit.addRecipe(wart);

        // Stop netherite armour being made
        for (String piece : new String[] {"helmet", "chestplate", "leggings", "boots"}) {
            Bukkit.removeRecipe(NamespacedKey.minecraft("netherite_" + piece + "_smithing"));
        }
    }

    // item on top, stick in the middle, item on the bottom = 2 rods
    private void column(String name, Material result, Material ends) {
        ShapedRecipe r = new ShapedRecipe(new NamespacedKey(this, name), new ItemStack(result, 2));
        r.shape("E", "S", "E");
        r.setIngredient('E', ends);
        r.setIngredient('S', Material.STICK);
        Bukkit.addRecipe(r);
    }
}
