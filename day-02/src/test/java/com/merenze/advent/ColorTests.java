package com.merenze.advent;
import org.junit.jupiter.api.Test;

public class ColorTests {
    @Test
    public void colorsFollowCycleOrder() {
        assertArrayEquals(
            new Color[]{Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.BLUE, Color.VIOLET},
            Color.values()
        );
    }

}
