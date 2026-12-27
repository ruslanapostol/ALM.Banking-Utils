package dev.andrylat.bankingutils.card;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LuhnChecksumTest {

    @Test
    void isValid_whenNumberIs79927398713_returnsTrue() {
        boolean result = LuhnChecksum.isValid("79927398713");

        assertTrue(result);
    }

    @Test
    void isValid_whenNumberIs79927398710_returnsFalse() {
        boolean result = LuhnChecksum.isValid("79927398710");

        assertFalse(result);
    }
}
