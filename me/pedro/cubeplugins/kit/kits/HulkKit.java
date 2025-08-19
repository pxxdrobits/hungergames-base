package me.pedro.cubeplugins.kit.kits;

import me.pedro.cubeplugins.kit.Kit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public class HulkKit extends Kit {
    
    public HulkKit() {
        super();
        setCooldownSeconds(15.0);
        setDescription("§7Empurre seus inimigos com força sobrenatural!");
        setItems(createKitItem(Material.SADDLE, "§aHulk"));
    }
    
    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.SADDLE);
    }
    
    @Override
    public String getDescription() {
        return "§7Empurre seus inimigos com força sobrenatural!";
    }
    
    @Override
    public void giveKitItems(Player player) {
    }
    
    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player) || !(event.getEntity() instanceof Player)) {
            return;
        }
        
        Player damager = (Player) event.getDamager();
        Player victim = (Player) event.getEntity();
        
        if (damager.getItemInHand() != null && 
            isKitItem(damager.getItemInHand(), Material.SADDLE, "§aHulk")) {
            
            if (inCooldown(damager)) {
                sendCooldown(damager);
                return;
            }
            
            Vector direction = victim.getLocation().subtract(damager.getLocation()).toVector();
            direction.normalize();
            direction.multiply(2.5);
            direction.setY(0.8);
            
            victim.setVelocity(direction);
            addCooldown(damager);
            
            damager.sendMessage("§a§lHULK! §aVocê empurrou " + victim.getName() + "!");
            victim.sendMessage("§c§lHULK! §cVocê foi empurrado por " + damager.getName() + "!");
        }
    }
}
