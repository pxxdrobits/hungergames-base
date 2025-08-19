package me.pedro.cubeplugins.game;

import me.pedro.cubeplugins.Main;
import me.pedro.cubeplugins.game.timer.GameTimer;
import me.pedro.cubeplugins.utils.Formatter;
import org.bukkit.Bukkit;

public class Game {
    
    private GameStage stage;
    private GameTimer timer;
    private int time;
    private boolean running;
    
    public Game() {
        setStage(GameStage.STARTING);
        this.running = false;
        this.timer = new GameTimer(this);
        
        Bukkit.getScheduler().scheduleSyncRepeatingTask(Main.getInstance(), timer, 0L, 20L);
    }
    
    public void setStage(GameStage newStage) {
        if (newStage == GameStage.ENDING) {
            running = false;
        } else {
            this.time = newStage.getStartTime();
        }
        
        this.stage = newStage;
        
        switch (newStage) {
            case INVINCIBILITY:
                Bukkit.broadcastMessage("§a§lHARDCORE GAMES");
                Bukkit.broadcastMessage("§7A invencibilidade acabará em §c" + getFormattedTime());
                break;
            case IN_GAME:
                Bukkit.broadcastMessage("§c§lINVENCIBILIDADE ACABOU!");
                Bukkit.broadcastMessage("§7Agora você pode tomar dano e atacar outros jogadores!");
                break;
            case ENDING:
                Bukkit.broadcastMessage("§a§lJOGO FINALIZADO!");
                break;
        }
    }
    
    public String getFormattedTime() {
        return Formatter.formatTime(time);
    }
    
    public void moveTime() {
        if (stage.isIncrement()) {
            time++;
        } else {
            time--;
        }
    }
    
    public void startTimer() {
        this.running = true;
    }
    
    public void stopTimer() {
        this.running = false;
    }
    
    public GameStage getStage() { return stage; }
    public GameTimer getTimer() { return timer; }
    public int getTime() { return time; }
    public boolean isRunning() { return running; }
    
    public void setTime(int time) { this.time = time; }
    public void setRunning(boolean running) { this.running = running; }
}
