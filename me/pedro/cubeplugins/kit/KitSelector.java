package me.pedro.cubeplugins.kit;

import me.pedro.cubeplugins.kit.kits.*;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class KitSelector {
    
    private static final Map<UUID, Kit> selectedKits = new HashMap<>();
    
    public static void openKitSelector(Player player) {
        Inventory inv = Bukkit.createInventory(null, 27, "§aSelecione seu kit");
        
        ItemStack kangaroo = new ItemStack(Material.FIREWORK);
        ItemMeta kangarooMeta = kangaroo.getItemMeta();
        kangarooMeta.setDisplayName("§aKangaroo");
        kangarooMeta.setLore(Arrays.asList(
            "§7Use seu foguete para se locomover",
            "§7rapidamente pelo mapa.",
            "",
            "§eCooldown: §c10 segundos",
            "",
            "§eClique para selecionar!"
        ));
        kangaroo.setItemMeta(kangarooMeta);
        
        ItemStack hulk = new ItemStack(Material.SADDLE);
        ItemMeta hulkMeta = hulk.getItemMeta();
        hulkMeta.setDisplayName("§aHulk");
        hulkMeta.setLore(Arrays.asList(
            "§7Empurre seus inimigos com",
            "§7força sobrenatural!",
            "",
            "§eCooldown: §c15 segundos",
            "",
            "§eClique para selecionar!"
        ));
        hulk.setItemMeta(hulkMeta);
        
        ItemStack flash = new ItemStack(Material.REDSTONE_TORCH_ON);
        ItemMeta flashMeta = flash.getItemMeta();
        flashMeta.setDisplayName("§aFlash");
        flashMeta.setLore(Arrays.asList(
            "§7Corra na velocidade da luz",
            "§7por alguns segundos!",
            "",
            "§eCooldown: §c25 segundos",
            "",
            "§eClique para selecionar!"
        ));
        flash.setItemMeta(flashMeta);
        
        ItemStack invisivel = new ItemStack(Material.SNOW_BALL);
        ItemMeta invisivelMeta = invisivel.getItemMeta();
        invisivelMeta.setDisplayName("§aInvisivel");
        invisivelMeta.setLore(Arrays.asList(
            "§7Teleporte-se para onde sua",
            "§7snowball cair e fique invisível!",
            "",
            "§eCooldown: §c8 segundos",
            "",
            "§eClique para selecionar!"
        ));
        invisivel.setItemMeta(invisivelMeta);
        
        ItemStack nenhum = new ItemStack(Material.BARRIER);
        ItemMeta nenhumMeta = nenhum.getItemMeta();
        nenhumMeta.setDisplayName("§cNenhum");
        nenhumMeta.setLore(Arrays.asList(
            "§7Jogar sem kit especial.",
            "",
            "§eClique para selecionar!"
        ));
        nenhum.setItemMeta(nenhumMeta);
        
        inv.setItem(10, kangaroo);
        inv.setItem(12, hulk);
        inv.setItem(14, flash);
        inv.setItem(16, invisivel);
        inv.setItem(22, nenhum);
        
        player.openInventory(inv);
    }
    
    public static void selectKit(Player player, String kitName) {
        Kit selectedKit = null;
        
        switch (kitName.toLowerCase()) {
            case "kangaroo":
                selectedKit = new KangarooKit();
                break;
            case "hulk":
                selectedKit = new HulkKit();
                break;
            case "flash":
                selectedKit = new FlashKit();
                break;
            case "invisivel":
                selectedKit = new InvisivelKit();
                break;
            case "nenhum":
                selectedKit = null;
                break;
        }
        
        selectedKits.put(player.getUniqueId(), selectedKit);
        
        String kitDisplayName = selectedKit != null ? selectedKit.getName() : "Nenhum";
        player.sendMessage("§a§lKIT SELECIONADO! §aVocê escolheu o kit §f" + kitDisplayName + "§a!");
        
        player.closeInventory();
        
        if (selectedKit != null) {
            selectedKit.giveKitItems(player);
        }
    }
    
    public static void giveKitSelector(Player player) {
        ItemStack kitSelector = new ItemStack(Material.CHEST);
        ItemMeta meta = kitSelector.getItemMeta();
        meta.setDisplayName("§aSelecione seu kit");
        meta.setLore(Arrays.asList(
            "§7Clique para abrir o menu",
            "§7de seleção de kits!"
        ));
        kitSelector.setItemMeta(meta);
        
        player.getInventory().setItem(4, kitSelector);
    }
    
    public static Kit getSelectedKit(Player player) {
        return selectedKits.get(player.getUniqueId());
    }
    
    public static void removeSelectedKit(Player player) {
        selectedKits.remove(player.getUniqueId());
    }
}
