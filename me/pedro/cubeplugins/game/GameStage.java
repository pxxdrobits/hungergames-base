package me.pedro.cubeplugins.game;

public enum GameStage {
    
    STARTING(0, false, "Aguardando"),
    INVINCIBILITY(180, false, "Invencibilidade"),
    IN_GAME(600, true, "Em jogo"),
    ENDING(0, false, "Finalizando");
    
    private final int startTime;
    private final boolean increment;
    private final String name;
    
    GameStage(int startTime, boolean increment, String name) {
        this.startTime = startTime;
        this.increment = increment;
        this.name = name;
    }
    
    public int getStartTime() {
        return startTime;
    }
    
    public boolean isIncrement() {
        return increment;
    }
    
    public String getName() {
        return name;
    }
}
