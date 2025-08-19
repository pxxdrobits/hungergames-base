package me.pedro.cubeplugins.commands;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GamemodeCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        
        if (!sender.hasPermission("hg.gamemode")) {
            sender.sendMessage("§c§lERRO! §cVocê não tem permissão.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage("§cUso correto: /gm [modo]");
            return true;
        }

        GameMode gameMode = parseGameMode(args[0]);
        if (gameMode == null) {
            sender.sendMessage("§c§lERRO! §cModo de jogo inválido!");
            return true;
        }

        Player target;
        
        if (args.length >= 2) {
            target = Bukkit.getPlayer(args[1]);
            if (target == null) {
                sender.sendMessage("§c§lERRO! §cJogador '" + args[1] + "' não encontrado ou não está online!");
                return true;
            }
        } else {
            if (!(sender instanceof Player)) {
                sender.sendMessage("§c§lERRO! §cVocê deve especificar um jogador quando usar pelo console!");
                return true;
            }
            target = (Player) sender;
        }

        target.setGameMode(gameMode);
        
        String gameModeName = getGameModeName(gameMode);
        
        if (target == sender) {
            sender.sendMessage("§aSeu modo de jogo foi alterado para §f" + gameModeName + "§a!");
        } else {
            sender.sendMessage("§aModo de jogo de §f" + target.getName() + "§a alterado para §f" + gameModeName + "§a!");
            target.sendMessage("§aSeu modo de jogo foi alterado para §f" + gameModeName + "§a!");
        }
        
        return true;
    }

    private GameMode parseGameMode(String input) {
        switch (input.toLowerCase()) {
            case "0":
            case "survival":
            case "s":
                return GameMode.SURVIVAL;
            case "1":
            case "creative":
            case "c":
                return GameMode.CREATIVE;
            case "2":
            case "adventure":
            case "a":
                return GameMode.ADVENTURE;
            case "3":
            case "spectator":
            case "sp":
                return GameMode.SPECTATOR;
            default:
                return null;
        }
    }

    private String getGameModeName(GameMode gameMode) {
        switch (gameMode) {
            case SURVIVAL:
                return "Survival";
            case CREATIVE:
                return "Creative";
            case ADVENTURE:
                return "Adventure";
            case SPECTATOR:
                return "Spectator";
            default:
                return "Desconhecido";
        }
    }
}
