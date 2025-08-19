package me.pedro.cubeplugins.commands;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ArenaCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("hg.arena")) {
            sender.sendMessage("§c§lERRO! §cVocê não tem permissão.");
            return true;
        }

        if (!(sender instanceof Player)) {
            sender.sendMessage("§cEste comando só pode ser usado por jogadores!");
            return true;
        }

        Player player = (Player) sender;

        if (args.length == 0) {
            player.sendMessage("§cUso correto: /arena <pequena|media|grande|extrema>");
            return true;
        }

        String arenaType = args[0].toLowerCase();
        
        switch (arenaType) {
            case "pequena":
                createArena(player, 10, "pequena");
                break;
            case "media":
                createArena(player, 15, "média");
                break;
            case "grande":
                createArena(player, 20, "grande");
                break;
            case "extrema":
                createArena(player, 25, "extrema");
                break;
            default:
                player.sendMessage("§c§lERRO! §cTipo de arena inválido!");
                player.sendMessage("§cTipos disponíveis: pequena, media, grande, extrema");
                return true;
        }

        return true;
    }

    private void createArena(Player player, int radius, String type) {
        Location center = player.getLocation();
        
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                if (x == -radius || x == radius || z == -radius || z == radius) {
                    Location loc = center.clone().add(x, 0, z);
                    loc.getBlock().setType(Material.BEDROCK);
                    
                    for (int y = 1; y <= 3; y++) {
                        loc.clone().add(0, y, 0).getBlock().setType(Material.GLASS);
                    }
                }
            }
        }
        
        for (int x = -radius + 1; x < radius; x++) {
            for (int z = -radius + 1; z < radius; z++) {
                for (int y = 1; y <= 10; y++) {
                    Location loc = center.clone().add(x, y, z);
                    loc.getBlock().setType(Material.AIR);
                }
            }
        }
        
        player.sendMessage("§a§lARENA! §aArena " + type + " criada com sucesso!");
        
        for (Player staff : Bukkit.getOnlinePlayers()) {
            if (staff.hasPermission("hg.arena") && !staff.equals(player)) {
                staff.sendMessage("§e§lSTAFF §e" + player.getName() + " criou uma arena " + type + "!");
            }
        }
    }
}
