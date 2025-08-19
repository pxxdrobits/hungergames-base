package me.pedro.cubeplugins;

import me.pedro.cubeplugins.commands.*;
import me.pedro.cubeplugins.game.Game;
import me.pedro.cubeplugins.kit.kits.KangarooKit;
import me.pedro.cubeplugins.kit.kits.HulkKit;
import me.pedro.cubeplugins.kit.kits.FlashKit;
import me.pedro.cubeplugins.kit.kits.InvisivelKit;
import me.pedro.cubeplugins.listeners.KitSelectorListener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    
    private static Main instance;
    private Game game;
    
    @Override
    public void onEnable() {
        instance = this;
        
        this.game = new Game();
        
        loadCommands();
        
        loadKits();
        loadListeners();
        
        getServer().getConsoleSender().sendMessage("[HardcoreGames] v" + getDescription().getVersion());
    }

    @Override
    public void onDisable() {
        getServer().getConsoleSender().sendMessage("[HardcoreGames] v" + getDescription().getVersion());
    }

    private void loadCommands() {
        getCommand("crash").setExecutor(new CrashCommand());
        getCommand("gm").setExecutor(new GamemodeCommand());
        getCommand("feast").setExecutor(new FeastCommand());
        getCommand("arena").setExecutor(new ArenaCommand());
        getCommand("iniciar").setExecutor(new IniciarCommand());
    }
    
    private void loadKits() {
        Bukkit.getPluginManager().registerEvents(new KangarooKit(), this);
        Bukkit.getPluginManager().registerEvents(new HulkKit(), this);
        Bukkit.getPluginManager().registerEvents(new FlashKit(), this);
        Bukkit.getPluginManager().registerEvents(new InvisivelKit(), this);
        
        getLogger().info("Kits carregados: Kangaroo, Hulk, Flash, Invisivel");
    }
    
    private void loadListeners() {
        Bukkit.getPluginManager().registerEvents(new KitSelectorListener(), this);
        
        getLogger().info("Listeners carregados: KitSelector");
    }
    
    public static Main getInstance() {
        return instance;
    }
    
    public Game getGame() {
        return game;
    }
}
