package dev.andrylat.bankingutils.card;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.List;


class ValidationResultTest {

    @Test
    void isValid_whenNoErrors_returnsTrue() {
        ValidationResult result = new ValidationResult(PaymentSystem.VISA, List.of());

        boolean actual = result.isValid();

        assertTrue(actual);
    }

    @Test
    void isValid_whenErrorsArePresent_returnsFalse() {
        ValidationResult result = new ValidationResult(PaymentSystem.VISA, List.of(ValidationError.INVALID_LENGTH));

        boolean actual = result.isValid();

        assertFalse(actual);
    }

}
