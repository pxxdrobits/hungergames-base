package me.pedro.cubeplugins.kit;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public abstract class Kit implements Listener {
    
    private final String name;
    private String description;
    private ItemStack icon;
    private List<ItemStack> items;
    private double cooldownSeconds;
    
    private final ConcurrentHashMap<UUID, Long> cooldowns = new ConcurrentHashMap<>();
    private final DecimalFormat formatter = new DecimalFormat("#.#");
    
    public Kit() {
        this.name = getClass().getSimpleName();
        this.items = new ArrayList<>();
        this.cooldownSeconds = 0.0;
    }
    
    public abstract ItemStack getIcon();
    public abstract String getDescription();
    public abstract void giveKitItems(Player player);
    
    public boolean inCooldown(Player player) {
        return cooldowns.containsKey(player.getUniqueId());
    }
    
    public void addCooldown(Player player) {
        addCooldown(player, cooldownSeconds);
    }
    
    public void addCooldown(Player player, double seconds) {
        cooldowns.put(player.getUniqueId(), System.currentTimeMillis());
        
        org.bukkit.Bukkit.getScheduler().runTaskLater(
            me.pedro.cubeplugins.Main.getInstance(),
            () -> {
                cooldowns.remove(player.getUniqueId());
                player.sendMessage("§a§lCOOLDOWN! §aSeu kit está pronto para usar novamente!");
            },
            (long) (seconds * 20)
        );
    }
    
    public void sendCooldown(Player player) {
        if (!inCooldown(player)) return;
        
        long timeLeft = cooldowns.get(player.getUniqueId());
        double secondsLeft = ((timeLeft / 1000.0) + cooldownSeconds) - (System.currentTimeMillis() / 1000.0);
        
        if (secondsLeft > 0) {
            player.sendMessage("§c§lCOOLDOWN! §cAguarde " + formatter.format(secondsLeft) + " segundos.");
        }
    }
    
    public boolean isKitItem(ItemStack item, Material material, String displayName) {
        if (item == null || item.getType() != material) return false;
        if (!item.hasItemMeta() || !item.getItemMeta().hasDisplayName()) return false;
        return item.getItemMeta().getDisplayName().equals(displayName);
    }
    
    public boolean isKitItem(ItemStack item, String displayName) {
        if (item == null || item.getType() == Material.AIR) return false;
        if (!item.hasItemMeta() || !item.getItemMeta().hasDisplayName()) return false;
        return item.getItemMeta().getDisplayName().equals(displayName);
    }
    
    public ItemStack createKitItem(Material material, String displayName) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(displayName);
        item.setItemMeta(meta);
        return item;
    }
    
    public String getName() { return name; }
    public List<ItemStack> getItems() { return items; }
    public double getCooldownSeconds() { return cooldownSeconds; }
    
    public void setDescription(String description) { this.description = description; }
    public void setIcon(ItemStack icon) { this.icon = icon; }
    public void setCooldownSeconds(double cooldownSeconds) { this.cooldownSeconds = cooldownSeconds; }
    public void setItems(ItemStack... items) { 
        this.items.clear();
        for (ItemStack item : items) {
            this.items.add(item);
        }
    }
}
