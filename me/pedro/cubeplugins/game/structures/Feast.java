package me.pedro.cubeplugins.game.structures;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Feast {
    
    private final Location location;
    private final List<Block> blocks;
    private final Random random;
    
    public Feast(Location location) {
        this.location = location;
        this.blocks = new ArrayList<>();
        this.random = new Random();
    }
    
    public void spawn() {
        createFeastStructure();
        
        addFeastItems();
    }
    
    private void createFeastStructure() {
        for (int x = -5; x <= 5; x++) {
            for (int z = -5; z <= 5; z++) {
                for (int y = 0; y <= 5; y++) {
                    Block block = location.clone().add(x, y, z).getBlock();
                    block.setType(Material.AIR);
                }
            }
        }
        
        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                Block block = location.clone().add(x, -1, z).getBlock();
                block.setType(Material.STONE);
                blocks.add(block);
            }
        }
        
        addChest(location.clone().add(0, 0, 0));
        addChest(location.clone().add(2, 0, 0));
        addChest(location.clone().add(-2, 0, 0));
        addChest(location.clone().add(0, 0, 2));
        addChest(location.clone().add(0, 0, -2));
    }
    
    private void addChest(Location loc) {
        Block block = loc.getBlock();
        block.setType(Material.CHEST);
        blocks.add(block);
    }
    
    private void addFeastItems() {
        for (Block block : blocks) {
            if (block.getType() == Material.CHEST) {
                Chest chest = (Chest) block.getState();
                
                chest.getInventory().addItem(new ItemStack(Material.DIAMOND_SWORD));
                chest.getInventory().addItem(new ItemStack(Material.DIAMOND_HELMET));
                chest.getInventory().addItem(new ItemStack(Material.DIAMOND_CHESTPLATE));
                chest.getInventory().addItem(new ItemStack(Material.COOKED_BEEF, 16));
                chest.getInventory().addItem(new ItemStack(Material.GOLDEN_APPLE, 3));
                
                if (random.nextBoolean()) {
                    chest.getInventory().addItem(new ItemStack(Material.ENCHANTMENT_TABLE));
                }
                
                if (random.nextInt(3) == 0) {
                    chest.getInventory().addItem(new ItemStack(Material.DIAMOND_PICKAXE));
                }
            }
        }
    }
    
    public Location getLocation() {
        return location;
    }
    
    public List<Block> getBlocks() {
        return blocks;
    }
}
