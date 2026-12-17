package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    @Test
    void fizzBuzzRange() {
        for (int i = 1; i <= 500; i++) {
            String expected = "";
            if (i % 5 == 0) {
                expected += "fizz";
            }
            if (i % 7 == 0) {
                expected += "buzz";
            }
            assertEquals(expected.isEmpty() ? Integer.toString(i) : expected, Main.fizzBuzz(i));
        }
    }

    @Test
    void reversesPhrase() {
        assertEquals("llatsni ekam", Main.reverse("make install"));
    }

    @Test
    void reversesEmptyString() {
        assertEquals("", Main.reverse(""));
    }

    @Test
    void twoRoots() {
        assertArrayEquals(new double[]{1, 2}, Main.roots(1, -3, 2), 1e-12);
    }

    @Test
    void doubleRoot() {
        assertArrayEquals(new double[]{-1}, Main.roots(1, 2, 1), 1e-12);
    }

    @Test
    void noRealRoots() {
        assertEquals(0, Main.roots(1, 0, 1).length);
    }

    @Test
    void rejectsNonQuadraticEquation() {
        assertThrows(IllegalArgumentException.class, () -> Main.roots(0, 2, 3));
    }

    @Test
    void sumsThroughTerm999() {
        // 1 / ((n-1)(n+2)) = (1/(n-1) - 1/(n+2)) / 3
        double expected = (1 + 0.5 + 1.0 / 3 - 1.0 / 999 - 1.0 / 1000 - 1.0 / 1001) / 3;
        assertEquals(expected, Main.seriesSum(), 1e-12);
    }

    @Test
    void oddAndEvenPalindromes() {
        assertTrue(Main.isPalindrome("шалаш"));
        assertTrue(Main.isPalindrome("abba"));
    }

    @Test
    void shortStrings() {
        assertTrue(Main.isPalindrome(""));
        assertTrue(Main.isPalindrome("я"));
    }

    @Test
    void differentCharacters() {
        assertFalse(Main.isPalindrome("строка"));
        assertFalse(Main.isPalindrome("Аба"));
    }
}
