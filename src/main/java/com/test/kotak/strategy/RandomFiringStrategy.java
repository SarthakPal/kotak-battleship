package com.test.kotak.strategy;

import com.test.kotak.model.Coordinate;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

// Strategy pattern: the default strategy. Fires at a random unused cell in the enemy's half.
public class RandomFiringStrategy implements FiringStrategy {

    private final int minX;   // first column of the ENEMY's half
    private final int maxX;   // last column of the ENEMY's half
    private final int size;   // number of rows
    private final Set<Coordinate> firedCells = new HashSet<>();   // cells already used
    private final Random random = new Random();

    public RandomFiringStrategy(int minX, int maxX, int size) {
        this.minX = minX;
        this.maxX = maxX;
        this.size = size;
    }

    // Set.add() returns false when the cell is already there. Then we pick again.
    @Override
    public Coordinate fire() {
        Coordinate cell = randomCell();
        while (!firedCells.add(cell)) {
            cell = randomCell();
        }
        return cell;
    }

    // Example: minX 3, maxX 5 -> nextInt(3) gives 0-2 -> plus 3 gives 3-5.
    private Coordinate randomCell() {
        int x = random.nextInt(maxX - minX + 1) + minX;
        int y = random.nextInt(size);
        return new Coordinate(x, y);
    }
}
