package me.pedro.cubeplugins.kit.kits;

import me.pedro.cubeplugins.kit.Kit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.projectiles.ProjectileSource;

public class InvisivelKit extends Kit {
    
    public InvisivelKit() {
        super();
        setCooldownSeconds(8.0);
        setDescription("§7Teleporte-se para onde sua snowball cair!");
        setItems(createKitItem(Material.SNOW_BALL, "§aInvisivel"));
    }
    
    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.SNOW_BALL);
    }
    
    @Override
    public String getDescription() {
        return "§7Teleporte-se para onde sua snowball cair!";
    }
    
    @Override
    public void giveKitItems(Player player) {
        player.getInventory().addItem(createKitItem(Material.SNOW_BALL, "§aInvisivel"));
    }
    
    @EventHandler
    public void onProjectileHit(ProjectileHitEvent event) {
        if (!(event.getEntity() instanceof Snowball)) return;
        
        Snowball snowball = (Snowball) event.getEntity();
        ProjectileSource shooter = snowball.getShooter();
        
        if (!(shooter instanceof Player)) return;
        
        Player player = (Player) shooter;
        
        if (player.getInventory().contains(Material.SNOW_BALL)) {
            if (inCooldown(player)) {
                sendCooldown(player);
                return;
            }
            
            player.teleport(snowball.getLocation().add(0, 1, 0));
            addCooldown(player);
            
            player.sendMessage("§a§lINVISIVEL! §aVocê se teleportou!");
            
            player.getWorld().playEffect(player.getLocation(), org.bukkit.Effect.ENDER_SIGNAL, 1);
        }
    }
    
    @EventHandler
    public void onSneak(PlayerToggleSneakEvent event) {
        Player player = event.getPlayer();
        
        if (event.isSneaking() && player.getInventory().contains(Material.SNOW_BALL)) {
            if (!inCooldown(player)) {
                player.addPotionEffect(new org.bukkit.potion.PotionEffect(
                    org.bukkit.potion.PotionEffectType.INVISIBILITY, 100, 0)); // 5 segundos
                player.sendMessage("§a§lINVISIVEL! §aVocê ficou invisível!");
            }
        }
    }
    
    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player) {
            Player player = (Player) event.getDamager();
            if (player.hasPotionEffect(org.bukkit.potion.PotionEffectType.INVISIBILITY)) {
                player.removePotionEffect(org.bukkit.potion.PotionEffectType.INVISIBILITY);
            }
        }
        
        if (event.getEntity() instanceof Player) {
            Player player = (Player) event.getEntity();
            if (player.hasPotionEffect(org.bukkit.potion.PotionEffectType.INVISIBILITY)) {
                player.removePotionEffect(org.bukkit.potion.PotionEffectType.INVISIBILITY);
            }
        }
    }
}
