package com.merenze.advent;

public class GridAlignedSquareCounter implements SquareCounter {
    /** (non-Javadoc)
     * @see com.merenze.advent.SquareCounter#countSquares(com.merenze.advent.Forest)
     */
    @Override
    public int countSquares(Forest forest) {
        var total = 0;
        for (int col = 0; col < forest.getWidth(); col++) {
            for (int row = 0; row < forest.getWidth(); row++) {
                total += countSquaresFrom(forest, row, col);
            }
        }

        return total;
    }

    private static int countSquaresFrom(Forest forest, int startRow, int startCol) {
        var count = 0;
        for (int squareLength = 1; canBuildSquareFrom(forest, startRow, startCol, squareLength); squareLength++) {
            if (isTreeSquare(forest, startRow, startCol, squareLength)) {
                count += 1;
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
}
