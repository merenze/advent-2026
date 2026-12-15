package com.merenze.advent;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProgramParser {
    private static final Map<Character, Color> CODES = Map.of(
        'r', Color.RED,
        'o', Color.ORANGE,
        'y', Color.YELLOW,
        'g', Color.GREEN,
        'b', Color.BLUE,
        'v', Color.VIOLET
    );
    
    public List<Color> parse(String programString) {
        var program = new ArrayList<Color>();
        for (char c : programString.toCharArray()) {
            program.add(CODES.get(c));
        }
        return program;
    }
}
