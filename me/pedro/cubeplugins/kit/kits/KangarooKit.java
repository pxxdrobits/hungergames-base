package me.pedro.cubeplugins.kit.kits;

import me.pedro.cubeplugins.kit.Kit;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class KangarooKit extends Kit {
    
    private static final List<UUID> kangarooUses = new ArrayList<>();
    
    public KangarooKit() {
        super();
        setCooldownSeconds(10.0);
        setDescription("§7Use seu foguete para se locomover rapidamente pelo mapa.");
        setItems(createKitItem(Material.FIREWORK, "§aKangaroo"));
    }
    
    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.FIREWORK);
    }
    
    @Override
    public String getDescription() {
        return "§7Use seu foguete para se locomover rapidamente pelo mapa.";
    }
    
    @Override
    public void giveKitItems(Player player) {
        player.getInventory().addItem(createKitItem(Material.FIREWORK, "§aKangaroo"));
    }
    
    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        
        if (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK ||
            event.getAction() == Action.LEFT_CLICK_AIR || event.getAction() == Action.LEFT_CLICK_BLOCK) {
            
            if (isKitItem(event.getItem(), Material.FIREWORK, "§aKangaroo")) {
                event.setCancelled(true);
                
                if (kangarooUses.contains(player.getUniqueId())) {
                    return;
                }
                
                if (inCooldown(player)) {
                    sendCooldown(player);
                    return;
                }
                
                useKangaroo(player);
            }
        }
    }
    
    private void useKangaroo(Player player) {
        Vector vector = player.getEyeLocation().getDirection();
        
        if (player.isSneaking()) {
            vector = vector.multiply(1.92).setY(0.5);
        } else {
            vector = vector.multiply(0.5).setY(1.0);
        }
        
        player.setFallDistance(-1.0f);
        player.setVelocity(vector);
        
        kangarooUses.add(player.getUniqueId());
        addCooldown(player);
        
        player.sendMessage("§a§lKANGAROO! §aVocê usou seu pulo!");
    }
    
    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        
        if (kangarooUses.contains(player.getUniqueId())) {
            if (player.getLocation().getBlock().getRelative(BlockFace.DOWN).getType() != Material.AIR || 
                player.isOnGround()) {
                kangarooUses.remove(player.getUniqueId());
            }
        }
    }
    
    @EventHandler
    public void onDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        
        Player player = (Player) event.getEntity();
        
        if (event.getCause() == EntityDamageEvent.DamageCause.FALL) {
            if (player.getInventory().contains(Material.FIREWORK)) {
                if (event.getDamage() > 7.0) {
                    event.setDamage(5.0);
                } else if (event.getDamage() < 2.0) {
                    event.setCancelled(true);
                }
            }
        }
    }
}
