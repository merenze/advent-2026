package com.merenze.advent;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var parser = new ProgramParser();
        var aggregator = new DistanceAggregator(Color.RED);

        var input = getInput();
        var program = parser.parse(input);

        var distance = aggregator.getTotalDistance(program);
        System.out.println(distance);
    }

    private static String getInput() {
        var scanner = new Scanner(System.in);
        var input = scanner.nextLine();
        scanner.close();

        return input;
    }
}