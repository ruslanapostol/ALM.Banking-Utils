package dev.andrylat.bankingutils.card;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PaymentSystemTest {

    @Test
    void fromCardNumber_whenNumberStartsWith4_returnsVisa() {
        String cardNumber = "4234123412341234";
        Optional<PaymentSystem> expected = Optional.of(PaymentSystem.VISA);

        Optional<PaymentSystem> actual = PaymentSystem.fromCardNumber(cardNumber);

        assertEquals(expected, actual);
    }

    @Test
    void fromCardNumber_whenNumberStartsWith51_returnsMastercard() {
        String cardNumber = "5157623862386238";
        Optional<PaymentSystem> expected = Optional.of(PaymentSystem.MASTERCARD);

        Optional<PaymentSystem> actual = PaymentSystem.fromCardNumber(cardNumber);

        assertEquals(expected, actual);
    }

    @Test
    void fromCardNumber_whenNumberStartsWith55_returnsMastercard() {
        String cardNumber = "5554123412341234";
        Optional<PaymentSystem> expected = Optional.of(PaymentSystem.MASTERCARD);

        Optional<PaymentSystem> actual = PaymentSystem.fromCardNumber(cardNumber);

        assertEquals(expected, actual);
    }

    @Test
    void fromCardNumber_whenNumberStartsWith56_returnsEmpty() {
        String cardNumber = "5654123412341234";
        Optional<PaymentSystem> expected = Optional.empty();

        Optional<PaymentSystem> actual = PaymentSystem.fromCardNumber(cardNumber);

        assertEquals(expected, actual);
    }

    @Test
    void fromCardNumber_whenPrefixIsUnknown_returnsEmpty() {
        String cardNumber = "1255135513551555";
        Optional<PaymentSystem> expected = Optional.empty();

        Optional<PaymentSystem> actual = PaymentSystem.fromCardNumber(cardNumber);

        assertEquals(expected, actual);
    }


}