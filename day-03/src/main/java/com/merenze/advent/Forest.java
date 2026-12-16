package com.merenze.advent;

import java.util.Arrays;

public class Forest {
    private final boolean[][] map;

    private Forest(boolean[][] map) {
        this.map = map;
    }

    public int getWidth() {
        return map.length;
    }

    public int getHeight() {
        return map[0].length;
    }

    public boolean isTree(int row, int col) {
        return map[col][row];
    }

    public static class Builder {
        private final boolean[][] map;

        public Builder(int width, int height) {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Width and height must be positive");
            }
            
            map = new boolean[width][];
            for (int i = 0; i < width; i++) {
                map[i] = new boolean[height];
            }
        }

        public Builder setTree(int row, int col) {
            map[col][row] = true;
            return this;
        }

        public Forest build() {
            var map = new boolean[this.map.length][];
            for (int i = 0; i < map.length; i++) {
                map[i] = Arrays.copyOf(this.map[i], this.map[i].length);
            }

            return new Forest(map);
        }
    }
}
