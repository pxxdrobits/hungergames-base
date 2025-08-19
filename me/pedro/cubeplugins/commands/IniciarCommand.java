package me.pedro.cubeplugins.commands;

import me.pedro.cubeplugins.Main;
import me.pedro.cubeplugins.game.GameStage;
import me.pedro.cubeplugins.kit.KitSelector;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class IniciarCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("hg.iniciar")) {
            sender.sendMessage("§c§lERRO! §cVocê não tem permissão.");
            return true;
        }
        
        if (Main.getInstance().getGame().isRunning()) {
            sender.sendMessage("§c§lERRO! §cO jogo já está em andamento!");
            return true;
        }
        
        int playersOnline = Bukkit.getOnlinePlayers().size();
        if (playersOnline < 2) {
            sender.sendMessage("§c§lERRO! §cPelo menos 2 jogadores são necessários para iniciar!");
            return true;
        }
        
        startGame();
        
        sender.sendMessage("§a§lJOGO INICIADO! §aO Hardcore Games foi iniciado com sucesso!");
        
        return true;
    }

    private void startGame() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.teleport(player.getWorld().getSpawnLocation());
            
            player.setGameMode(GameMode.SURVIVAL);
            
            player.getInventory().clear();
            
            giveStartingItems(player);
            
            player.setHealth(20.0);
            player.setFoodLevel(20);
            player.setSaturation(20);
            
            player.getActivePotionEffects().clear();
        }
        
        Main.getInstance().getGame().setStage(GameStage.INVINCIBILITY);
        Main.getInstance().getGame().startTimer();
        
        Bukkit.broadcastMessage("");
        Bukkit.broadcastMessage("§a§l▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬");
        Bukkit.broadcastMessage("§f§l                        HARDCORE GAMES");
        Bukkit.broadcastMessage("");
        Bukkit.broadcastMessage("§7                   O jogo começou! Boa sorte!");
        Bukkit.broadcastMessage("§7              Invencibilidade por §c3 minutos§7!");
        Bukkit.broadcastMessage("");
        Bukkit.broadcastMessage("§a§l▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬");
        Bukkit.broadcastMessage("");
    }

    private void giveStartingItems(Player player) {
        player.getInventory().addItem(
                new org.bukkit.inventory.ItemStack(org.bukkit.Material.COMPASS)
        );
        
        KitSelector.giveKitSelector(player);
    }
}
