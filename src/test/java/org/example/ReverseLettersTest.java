package org.example;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ReverseLettersTest {
    private ReverseLetter reverseLetter = new ReverseLetter();

    @Test
    public void reverseLetters_inputWithSymbolsAndNumbers_shouldReverse() {
        String result = reverseLetter.reverseLetters("J@va the be$t!123");
        assertEquals("t@eb eht av$J!123", result);
    }

    @Test
    public void reverseLetters_inputEmptyLine_shouldStayEmpty() {
        String result = reverseLetter.reverseLetters("");
        assertEquals("", result);
    }

    @Test
    public void reverseLetters_inputOneLetter_noChanges() {
        String result = reverseLetter.reverseLetters("a");
        assertEquals("a", result);
    }

    @Test
    public void reverseLetters_inputOnlySymbolsAndNumbers_noChanges() {
        String result = reverseLetter.reverseLetters("123 !@#");
        assertEquals("123 !@#", result);
    }

    @Test
    public void reverseLetters_inputOnlyLetters_shouldReverse() {
        String result = reverseLetter.reverseLetters("abcd");
        assertEquals("dcba", result);
    }

    @Test
    public void reverseLetters_inputWithSymbolsInCenterAndToEdges_shouldReverseOnlyLetters() {
        String result = reverseLetter.reverseLetters("!Javat@hebest?");
        assertEquals("!tsebe@htavaJ?", result);
    }

    @Test
    @DisplayName("Буква движется вместе со своим регистром")
    public void reverseLetters_registerSensitivity_shouldReverseWithRegister() {
        String result = reverseLetter.reverseLetters("JaVa tHe BeST");
        assertEquals("TSeB eHt aVaJ", result);
    }

    @Test
    public void reverseLetters_inputNull_shouldThrowException() {
        assertThrows(NullPointerException.class,
                () -> reverseLetter.reverseLetters(null));
    }

    @Test
    public void reverseLetters_inputNull_shouldThrowExceptionMessage() {
        NullPointerException ex = assertThrows(NullPointerException.class,
                () -> reverseLetter.reverseLetters(null));
        assertEquals("Значение не должно быть null", ex.getMessage());
    }
}