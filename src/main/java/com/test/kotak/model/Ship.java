package com.test.kotak.model;

// One square ship. We store only its bottom-left cell and its size.
// Every other cell can be worked out from these.
public class Ship {

    private final String name;   // "A-SH1"
    private final int startX;    // leftmost column
    private final int startY;    // lowest row
    private final int size;      // 2 means 2x2 cells
    private boolean destroyed;   // not final: becomes true after a hit

    // The question gives the CENTRE, so we move back by half the size.
    // Example: centre (4, 4), size 2 -> start (3, 3) -> columns 3-4, rows 3-4.
    public Ship(String name, int size, int centreX, int centreY) {
        this.name = name;
        this.size = size;
        this.startX = centreX - size / 2;
        this.startY = centreY - size / 2;
    }

    public void destroy() { destroyed = true; }

    public boolean isDestroyed() { return !destroyed; }

    public String getName() { return name; }

    // Is this cell part of the ship?
    // "<" and not "<=": start 3, size 2 covers 3 and 4, but not 5.
    public boolean covers(Coordinate cell) {
        return cell.getX() >= startX && cell.getX() < startX + size
                && cell.getY() >= startY && cell.getY() < startY + size;
    }

    // Two squares overlap when they share columns AND share rows.
    // "<" lets ships touch each other, which the question allows.
    public boolean overlaps(Ship other) {
        return startX < other.startX + other.size && other.startX < startX + size
                && startY < other.startY + other.size && other.startY < startY + size;
    }

    // Is the whole ship inside these columns and inside the board's rows?
    public boolean isInside(int minX, int maxX, int boardSize) {
        return startX >= minX && startX + size - 1 <= maxX
                && startY >= 0 && startY + size - 1 < boardSize;
    }

}
