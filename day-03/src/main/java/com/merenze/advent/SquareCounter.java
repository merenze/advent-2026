package com.merenze.advent;

public class SquareCounter {
    private final boolean withRotations;

    public SquareCounter() {
        this(false);
    }

    public SquareCounter(boolean withRotations) {
        this.withRotations = true;
    }
    
    public int countSquares(Forest forest) {
        var total = 0;
        for (int col = 0; col < forest.getWidth(); col++) {
            for (int row = 0; row < forest.getWidth(); row++) {
                total += countSquaresFrom(forest, row, col);
            }
        }
        return total;
    }

    private int countSquaresFrom(Forest forest, int startRow, int startCol) {
        var count = 0;
        for (int squareLength = 1; canBuildSquareFrom(forest, startRow, startCol, squareLength); squareLength++) {
            if (isTreeSquare(forest, startRow, startCol, squareLength)) {
                count += 1;
            }

            if (withRotations) {
                count += countRotatedSquaresFrom(forest, startRow, startCol);
            }
        }
        return count;
    }

    private static boolean canBuildSquareFrom(Forest forest, int row, int col, int squareLength) {
        return row + squareLength < forest.getHeight()
            && col + squareLength < forest.getWidth();
    }

    private static boolean isTreeSquare(Forest forest, int row, int col, int squareLength) {
        return forest.isTree(row, col)
            && forest.isTree(row + squareLength, col)
            && forest.isTree(row, col + squareLength)
            && forest.isTree(row + squareLength, col + squareLength);
    }

    private static int countRotatedSquaresFrom(Forest forest, int startRow, int startCol) {
        
        return 0;
    }
}
