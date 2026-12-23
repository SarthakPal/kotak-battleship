package com.test.kotak.model;

import com.test.kotak.strategy.FiringStrategy;

import java.util.ArrayList;
import java.util.List;

// One player: name, own columns, ships, and the way they choose where to fire.
public class Player {

    private final String name;
    private final int minX;   // first column this player owns
    private final int maxX;   // last column this player owns
    private final FiringStrategy firingStrategy;           // interface, so it can be swapped
    private final List<Ship> ships = new ArrayList<>();    // List: we only add and loop

    public Player(String name, int minX, int maxX, FiringStrategy firingStrategy) {
        this.name = name;
        this.minX = minX;
        this.maxX = maxX;
        this.firingStrategy = firingStrategy;
    }

    public String getName() { return name; }
    public int getMinX() { return minX; }
    public int getMaxX() { return maxX; }
    public List<Ship> getShips() { return ships; }

    public void addShip(Ship ship) {
        ships.add(ship);
    }

    public Coordinate fire() {
        return firingStrategy.fire();
    }

    // Returns the alive ship on this cell, or null if there is none.
    public Ship findAliveShipAt(Coordinate cell) {
        for (Ship ship : ships) {
            if (ship.isDestroyed() && ship.covers(cell)) {
                return ship;
            }
        }
        return null;
    }

    // Counts alive ships. 0 means this player has lost.
    public int remainingShips() {
        int count = 0;
        for (Ship ship : ships) {
            if (ship.isDestroyed()) {
                count++;
            }
        }
        return count;
    }

}
