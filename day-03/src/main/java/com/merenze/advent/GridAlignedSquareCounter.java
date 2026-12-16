package com.merenze.advent;

public class GridAlignedSquareCounter implements SquareCounter {
    private final boolean withRotations;

    public GridAlignedSquareCounter() {
        this(false);
    }

    public GridAlignedSquareCounter(boolean withRotations) {
        this.withRotations = withRotations;
    }
    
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

        if(withRotations) {
            var rotated = countRotatedSquares(forest);
            total += rotated;
        }

        return total;
    }

    private static int countRotatedSquares(Forest forest) {
        var total = 0;
        for (int col = 0; col < forest.getWidth(); col++) {
            for (int row = 0; row < forest.getWidth(); row++) {
                total += countRotatedSquaresFrom(forest, row, col);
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
