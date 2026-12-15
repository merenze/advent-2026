package com.merenze.advent;

public class Forest {
    private final boolean[][] map;

    private Forest(int width, int height) {
        map = new boolean[width][];
        for (int i = 0; i < width; i++) {
            map[i] = new boolean[height];
        }
    }

    public int getWidth() {
        return map.length;
    }

    public int getHeight() {
        return map[0].length;
    }

    public boolean isTree(int row, int col) {
        return false;
    }

    public static class Builder {
        private final Forest forest;

        public Builder(int width, int height) {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Width and height must be positive");
            }
            forest = new Forest(width, height);
        }

        public Builder setTree(int row, int col) {
            return null;
        }

        public Forest build() {
            return forest;
        }
    }
}
