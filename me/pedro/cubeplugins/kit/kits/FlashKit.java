package me.pedro.cubeplugins.kit.kits;

import me.pedro.cubeplugins.kit.Kit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class FlashKit extends Kit {
    
    public FlashKit() {
        super();
        setCooldownSeconds(25.0);
        setDescription("§7Corra na velocidade da luz por alguns segundos!");
        setItems(createKitItem(Material.REDSTONE_TORCH_ON, "§aFlash"));
    }
    
    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.REDSTONE_TORCH_ON);
    }
    
    @Override
    public String getDescription() {
        return "§7Corra na velocidade da luz por alguns segundos!";
    }
    
    @Override
    public void giveKitItems(Player player) {
        player.getInventory().addItem(createKitItem(Material.REDSTONE_TORCH_ON, "§aFlash"));
    }
    
    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        
        if (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            if (isKitItem(event.getItem(), Material.REDSTONE_TORCH_ON, "§aFlash")) {
                event.setCancelled(true);
                
                if (inCooldown(player)) {
                    sendCooldown(player);
                    return;
                }
                
                player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 2));
                player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, 100, 1));
                
                addCooldown(player);
                
                player.sendMessage("§a§lFLASH! §aVocê está correndo na velocidade da luz!");
                
                player.getWorld().playEffect(player.getLocation(), org.bukkit.Effect.MOBSPAWNER_FLAMES, 1);
            }
        }
    }
}
