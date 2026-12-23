package com.test.kotak.model;

// Holds the data of one game. The rules are in GameService.
public class Game {

    private final int size;   // N
    private final Player playerA;
    private final Player playerB;
    private boolean started;  // stops the game being played twice

    public Game(int size, Player playerA, Player playerB) {
        this.size = size;
        this.playerA = playerA;
        this.playerB = playerB;
    }

    public void start() { started = true; }
    public boolean isStarted() { return started; }
    public int getSize() { return size; }
    public Player getPlayerA() { return playerA; }
    public Player getPlayerB() { return playerB; }
}
