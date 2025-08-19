package me.pedro.cubeplugins.commands;

import me.pedro.cubeplugins.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class FeastCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cEste comando só pode ser usado por jogadores!");
            return true;
        }

        Player player = (Player) sender;
        
        if (Main.getInstance().getGame().getTimer().getFeast() == null) {
            player.sendMessage("§c§lERRO! §cO feast ainda não foi spawnado.");
            return true;
        }
        
        player.teleport(Main.getInstance().getGame().getTimer().getFeast().getLocation().clone().add(0, 1.2, 0));
        player.sendMessage("§a§lTELEPORTE! §aVocê foi teleportado para o feast!");
        
        return true;
    }
}
