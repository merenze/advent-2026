package com.merenze.advent;

public class RotatedSquareCounter implements SquareCounter {

    @Override
    public int countSquares(Forest forest) {
        var total = 0;
        for (int col = 0; col < forest.getWidth(); col++) {
            for (int row = 0; row < forest.getWidth(); row++) {
                total += countRotatedSquaresFrom(forest, row, col);
            }
        }
        return total;
    }

    private static int countRotatedSquaresFrom(Forest forest, int startRow, int startCol) {
        var count = 0;
        if (!forest.isTree(startRow, startCol)) {
            return count;
        }

        for (int row = 0; row < forest.getHeight(); row++) {
            for (int col = startCol + 1; col < forest.getWidth(); col++) {
                if (isRotatedSquare(forest, startRow, startCol, row, col)) {
                    count += 1;
                }
            }
        }
        return count;
    }

    private static boolean isRotatedSquare(Forest forest, int startRow, int startCol, int endRow, int endCol) {
        if (startRow == endRow) {
            return false;
        }

        record Point(int row, int col) {};

        var northwest = new Point(startRow, startCol);
        var northeast = new Point(endRow, endCol);

        if (!forest.isTree(northeast.row, northeast.col)) {
            return false;
        }

        var rowDelta = northeast.row - northwest.row;
        var colDelta = northeast.col - northwest.col;

        var southeast = new Point(northeast.row + colDelta, northeast.col - rowDelta);
        var southwest = new Point(southeast.row - rowDelta, southeast.col - colDelta);

        if (!isPointValid(forest, southwest.row, southwest.col)
            || !isPointValid(forest, southeast.row, southeast.col)) {
            return false;
        }

        return forest.isTree(southeast.row, southwest.col)
            && forest.isTree(southeast.row, southeast.col);
    }

    private static boolean isPointValid(Forest forest, int row, int col) {
        var width = forest.getWidth();
        var height = forest.getHeight();

        return 0 <= col && col < width
            && 0 <= row && row < height;
    }
    
}
