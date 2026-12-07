package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ReverseLettersTest {
    private ReverseLetter reverseLetter = new ReverseLetter();

    @Test
    public void reverseLetters_inputWithSymbolsAndNumbers_shouldReverse() {
        String result = reverseLetter.reverseLetters("J@va the be$t!123");
        Assertions.assertEquals("t@eb eht av$J!123", result);
    }

    @Test
    public void reverseLetters_inputEmptyLine_shouldStayEmpty() {
        String result = reverseLetter.reverseLetters("");
        Assertions.assertEquals("", result);
    }

    @Test
    public void reverseLetters_inputOneLetter_noChanges() {
        String result = reverseLetter.reverseLetters("a");
        Assertions.assertEquals("a", result);
    }

    @Test
    public void reverseLetters_inputOnlySymbolsAndNumbers_noChanges() {
        String result = reverseLetter.reverseLetters("123 !@#");
        Assertions.assertEquals("123 !@#", result);
    }

    @Test
    public void reverseLetters_inputOnlyLetters_shouldReverse() {
        String result = reverseLetter.reverseLetters("abcd");
        Assertions.assertEquals("dcba", result);
    }

    @Test
    public void reverseLetters_inputWithSymbolsInCenterAndToEdges_shouldReverseOnlyLetters() {
        String result = reverseLetter.reverseLetters("!Javat@hebest?");
        Assertions.assertEquals("!tsebe@htavaJ?", result);
    }

    @Test
    public void reverseLetters_registerSensitivity_shouldReverseWithRegister() {
        String result = reverseLetter.reverseLetters("JaVa tHe BeST");
        Assertions.assertEquals("TSeB eHt aVaJ", result);
    }
}