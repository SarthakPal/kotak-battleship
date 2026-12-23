package com.test.kotak.strategy;

import com.test.kotak.model.Coordinate;

// Strategy pattern: the interface. A new way of firing = a new class that implements this.
public interface FiringStrategy {
    Coordinate fire();
}
