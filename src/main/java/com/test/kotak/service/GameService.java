package com.test.kotak.service;

import com.test.kotak.exception.GameException;
import com.test.kotak.model.Coordinate;
import com.test.kotak.model.Game;
import com.test.kotak.model.Player;
import com.test.kotak.model.Ship;
import com.test.kotak.strategy.RandomFiringStrategy;

// All the game rules and the 4 APIs.
public class GameService {

    private Game game;   // null until initGame is called

    // Left half goes to A, right half goes to B. Each one fires at the OTHER half.
    public void initGame(int size) {
        if (size < 2 || size % 2 != 0) {
            throw new GameException("N must be an even number and at least 2");
        }
        int half = size / 2;
        Player playerA = new Player("PlayerA", 0, half - 1, new RandomFiringStrategy(half, size - 1, size));
        Player playerB = new Player("PlayerB", half, size - 1, new RandomFiringStrategy(0, half - 1, size));
        game = new Game(size, playerA, playerB);
    }

    // Check both ships first, then add both. So the fleets always stay equal.
    public void addShip(String id, int size, int xA, int yA, int xB, int yB) {
        checkGameIsReady();
        if (size < 1) {
            throw new GameException("Ship size must be at least 1");
        }
        Ship shipA = new Ship("A-" + id, size, xA, yA);
        Ship shipB = new Ship("B-" + id, size, xB, yB);
        validateShip(shipA, game.getPlayerA());
        validateShip(shipB, game.getPlayerB());
        game.getPlayerA().addShip(shipA);
        game.getPlayerB().addShip(shipB);
    }

    // A fires first. After each shot the players swap, until one has no ships left.
    public void startGame() {
        checkGameIsReady();
        if (game.getPlayerA().remainingShips() == 0) {
            throw new GameException("Add at least one ship before starting");
        }
        game.start();

        Player attacker = game.getPlayerA();
        Player defender = game.getPlayerB();
        while (true) {
            playTurn(attacker, defender);
            if (defender.remainingShips() == 0) {
                System.out.println("GameOver. " + attacker.getName() + " wins.");
                return;
            }
            Player temp = attacker;   // swap the two players
            attacker = defender;
            defender = temp;
        }
    }

    // Prints from the top row down, because (0, 0) is at the bottom-left.
    public void viewBattleField() {
        if (game == null) {
            throw new GameException("Call initGame first");
        }
        for (int y = game.getSize() - 1; y >= 0; y--) {
            for (int x = 0; x < game.getSize(); x++) {
                Coordinate cell = new Coordinate(x, y);
                Ship ship = game.getPlayerA().findAliveShipAt(cell);
                if (ship == null) {
                    ship = game.getPlayerB().findAliveShipAt(cell);
                }
                System.out.printf("%-8s", ship == null ? "." : ship.getName());
            }
            System.out.println();
        }
    }

    // One shot: pick a cell, check for a ship, destroy it, print the result.
    private void playTurn(Player attacker, Player defender) {
        Coordinate target = attacker.fire();
        Ship ship = defender.findAliveShipAt(target);
        String result = "\"Miss\"";
        if (ship != null) {
            ship.destroy();
            result = "\"Hit\" " + ship.getName() + " destroyed";
        }
        System.out.println(attacker.getName() + "'s turn: Missile fired at (" + target.getX() + ", "
                + target.getY() + ") : " + result
                + " : Ships Remaining - PlayerA:" + game.getPlayerA().remainingShips()
                + ", PlayerB:" + game.getPlayerB().remainingShips());
    }

    // The ship must fit in the player's half and must not overlap their other ships.
    private void validateShip(Ship ship, Player player) {
        if (!ship.isInside(player.getMinX(), player.getMaxX(), game.getSize())) {
            throw new GameException(ship.getName() + " does not fit inside " + player.getName() + "'s half");
        }
        for (Ship other : player.getShips()) {
            if (ship.overlaps(other)) {
                throw new GameException(ship.getName() + " overlaps " + other.getName());
            }
        }
    }

    // Used by addShip and startGame. Gives a clear error instead of a crash.
    private void checkGameIsReady() {
        if (game == null) {
            throw new GameException("Call initGame first");
        }
        if (game.isStarted()) {
            throw new GameException("Game already started. Call initGame for a new game");
        }
    }
}
