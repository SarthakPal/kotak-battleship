package com.test.kotak;

import com.test.kotak.exception.GameException;
import com.test.kotak.service.GameService;

// Runs the example from the question. Plain Java: no Spring annotations needed.
public class BattleshipApplication {

    public static void main(String[] args) {
        GameService gameService = new GameService();
        try {
            gameService.initGame(6);
            gameService.addShip("SH1", 2, 1, 5, 4, 4);
            gameService.viewBattleField();
            gameService.startGame();
        } catch (GameException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
