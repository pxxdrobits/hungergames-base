package me.pedro.cubeplugins.listeners;

import me.pedro.cubeplugins.kit.KitSelector;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;

public class KitSelectorListener implements Listener {
    
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        
        KitSelector.giveKitSelector(player);
        
        player.sendMessage("§a§lBEM-VINDO! §aUse o baú na sua hotbar para selecionar seu kit!");
    }
    
    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        
        if (event.getItem() != null && event.getItem().getType() == Material.CHEST) {
            if (event.getItem().hasItemMeta() && 
                event.getItem().getItemMeta().hasDisplayName() &&
                event.getItem().getItemMeta().getDisplayName().equals("§aSelecione seu kit")) {
                
                event.setCancelled(true);
                KitSelector.openKitSelector(player);
            }
        }
    }
    
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;
        
        Player player = (Player) event.getWhoClicked();
        
        if (event.getView().getTitle().equals("§aSelecione seu kit")) {
            event.setCancelled(true);
            
            if (event.getCurrentItem() == null || event.getCurrentItem().getType() == Material.AIR) {
                return;
            }
            
            String itemName = event.getCurrentItem().getItemMeta().getDisplayName();
            
            switch (itemName) {
                case "§aKangaroo":
                    KitSelector.selectKit(player, "kangaroo");
                    break;
                case "§aHulk":
                    KitSelector.selectKit(player, "hulk");
                    break;
                case "§aFlash":
                    KitSelector.selectKit(player, "flash");
                    break;
                case "§aInvisivel":
                    KitSelector.selectKit(player, "invisivel");
                    break;
                case "§cNenhum":
                    KitSelector.selectKit(player, "nenhum");
                    break;
            }
        }
    }
}
