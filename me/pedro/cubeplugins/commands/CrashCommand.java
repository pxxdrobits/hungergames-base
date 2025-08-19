package me.pedro.cubeplugins.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import me.pedro.cubeplugins.utils.CrashAPI;

public class CrashCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        
        if (!sender.hasPermission("hg.crash")) {
            sender.sendMessage("§c§lERRO! §cVocê não tem permissão.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage("§cUso correto: /crash [jogador]");
            return true;
        }

        String targetName = args[0];
        Player target = Bukkit.getPlayer(targetName);

        if (target == null) {
            sender.sendMessage("§c§lERRO! §cJogador '" + targetName + "' não encontrado ou não está online!");
            return true;
        }
        
        CrashAPI.crashPlayer(target);
        sender.sendMessage("§aJogador §f" + target.getName() + "§a foi crashado com sucesso!");
        
        return true;
    }
}
