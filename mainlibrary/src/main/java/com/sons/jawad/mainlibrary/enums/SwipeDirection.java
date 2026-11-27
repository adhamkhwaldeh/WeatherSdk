package com.sons.jawad.mainlibrary.enums;

public enum SwipeDirection {
    all(0), left(1), right(2), none(3);

    private final int value;

    SwipeDirection(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public SwipeDirection setValue(int value) {
        for (SwipeDirection direction : values()) {
            if (direction.getValue() == value) {
                return direction;
            }
        }
        return all;
    }

    public static SwipeDirection get(String swipeDirection) {
        if (swipeDirection.equalsIgnoreCase(all.name())) {
            return all;
        }

        if (swipeDirection.equalsIgnoreCase(left.name())) {
            return left;
        }

        if (swipeDirection.equalsIgnoreCase(right.name())) {
            return right;
        }

        if (swipeDirection.equalsIgnoreCase(none.name())) {
            return none;
        }
        return all;
    }
}
