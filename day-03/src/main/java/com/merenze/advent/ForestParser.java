package com.merenze.advent;

public class ForestParser {
    public Forest parse(String string) {var tokens = string.split("\\s+");
        var width = tokens[0].length();
        var height = tokens.length;

        var builder = new Forest.Builder(width, height);

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                if (tokens[row].charAt(col) == '#') {
                    builder.setTree(row, col);
                }
            }
        }

        return builder.build();
    }
}
