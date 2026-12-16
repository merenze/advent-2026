package com.merenze.advent;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var parser = new ForestParser();
        SquareCounter counter = new GridAlignedSquareCounter();

        var input = getInput();
        var forest = parser.parse(input);

        var squareCount = counter.countSquares(forest);
        System.out.println(squareCount);
    }

    private static String getInput() {
        var scanner = new Scanner(System.in);
        var builder = new StringBuilder();
        while (scanner.hasNext()) {
            builder.append(scanner.nextLine() + "\n");
        }
        scanner.close();
        return builder.toString();
    }
}