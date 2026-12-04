package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ReverseLettersTest {
    private ReverseLetter reverseLetter = new ReverseLetter();

    @Test
    public void ReverseLetter_defaultCase() {
        String result = reverseLetter.reverseLetters("J@va the be$t!123");
        Assertions.assertEquals("t@eb eht av$J!123", result);
    }
}
