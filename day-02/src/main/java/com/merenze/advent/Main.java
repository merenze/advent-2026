package com.merenze.advent;

import java.util.Scanner;

public class Main {
    private static final Color START_COLOR = Color.RED;
    public static void main(String[] args) {
        var parser = new ProgramParser();
        var aggregator = new DistanceAggregator(START_COLOR);

        var input = getInput();
        var program = parser.parse(input);

        if (isRearrangeEnabled(args)) {
            var rearranger = new ProgramRearranger(START_COLOR);
            program = rearranger.getRearranged(program);
        }

        var distance = aggregator.getTotalDistance(program);
        System.out.println(distance);
    }

    private static String getInput() {
        var scanner = new Scanner(System.in);
        var input = scanner.nextLine();
        scanner.close();

        return input;
    }

    private static boolean isRearrangeEnabled(String[] args) {
        return args.length > 0 && args[0].equals("--rearrange");
    }
}