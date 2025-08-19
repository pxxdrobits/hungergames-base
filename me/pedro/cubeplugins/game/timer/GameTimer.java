package me.pedro.cubeplugins.game.timer;

import me.pedro.cubeplugins.game.Game;
import me.pedro.cubeplugins.game.GameStage;
import me.pedro.cubeplugins.game.structures.Feast;
import org.bukkit.Bukkit;
import org.bukkit.Location;

public class GameTimer implements Runnable {
    
    private final Game game;
    private Feast feast;
    
    public GameTimer(Game game) {
        this.game = game;
    }
    
    @Override
    public void run() {
        if (!game.isRunning()) return;
        
        game.moveTime();
        
        if (game.getStage() == GameStage.INVINCIBILITY && game.getTime() <= 0) {
            game.setStage(GameStage.IN_GAME);
        }
        
        handleTimeEvents();
    }
    
    private void handleTimeEvents() {
        int time = game.getTime();
        
        if (game.getStage() == GameStage.INVINCIBILITY) {
            if (time == 30 || time == 10 || time == 5 || time == 3 || time == 2 || time == 1) {
                Bukkit.broadcastMessage("§eInvencibilidade acaba em §c" + time + "§e segundos!");
            }
        }
        
        if (game.getStage() == GameStage.IN_GAME) {
            if (time == 300) {
                spawnFeast();
                Bukkit.broadcastMessage("§6§lFEAST §espawnado! Digite §a/feast §epara ir até lá!");
            }
            
            if (time == 240 || time == 180 || time == 120 || time == 60 || time == 30) {
                int minutes = time / 60;
                int seconds = time % 60;
                String timeStr = minutes > 0 ? minutes + " minutos" : seconds + " segundos";
                Bukkit.broadcastMessage("§6Feast será spawnado em §c" + timeStr + "§6!");
            }
        }
    }
    
    private void spawnFeast() {
        Location feastLocation = new Location(Bukkit.getWorlds().get(0), 0, 100, 0);
        this.feast = new Feast(feastLocation);
        feast.spawn();
    }
    
    public Feast getFeast() {
        return feast;
    }
}
