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
    void fromCardNumber_whenNumberStartsWith35_returnsJcb() {
        String cardNumber = "3534323442345234";
        Optional<PaymentSystem> expected = Optional.of(PaymentSystem.JCB);

        Optional<PaymentSystem> actual = PaymentSystem.fromCardNumber(cardNumber);

        assertEquals(expected, actual);
    }

    @Test
    void fromCardNumber_whenNumberStartsWith34_returnsAmericanExpress() {
        String cardNumber = "3411111122226523";
        Optional<PaymentSystem> expected = Optional.of(PaymentSystem.AMERICAN_EXPRESS);

        Optional<PaymentSystem> actual = PaymentSystem.fromCardNumber(cardNumber);

        assertEquals(expected, actual);
    }

    @Test
    void fromCardNumber_whenNumberStartsWith37_returnsAmericanExpress() {
        String cardNumber = "3709123411114590";
        Optional<PaymentSystem> expected = Optional.of(PaymentSystem.AMERICAN_EXPRESS);

        Optional<PaymentSystem> actual = PaymentSystem.fromCardNumber(cardNumber);

        assertEquals(expected, actual);
    }

    @Test
    void fromCardNumber_whenNumberStartsWith36_returnsDinersClub() {
        String cardNumber = "3612239830703333";
        Optional<PaymentSystem> expected = Optional.of(PaymentSystem.DINERS_CLUB);

        Optional<PaymentSystem> actual = PaymentSystem.fromCardNumber(cardNumber);

        assertEquals(expected, actual);
    }

    @Test
    void fromCardNumber_whenNumberStartsWith38_returnsDinersClub() {
        String cardNumber = "3834060624560600";
        Optional<PaymentSystem> expected = Optional.of(PaymentSystem.DINERS_CLUB);

        Optional<PaymentSystem> actual = PaymentSystem.fromCardNumber(cardNumber);

        assertEquals(expected, actual);
    }

    @Test
    void fromCardNumber_whenNumberStartsWith6011_returnsDiscover() {
        String cardNumber = "6011226792312424";
        Optional<PaymentSystem> expected = Optional.of(PaymentSystem.DISCOVER);

        Optional<PaymentSystem> actual = PaymentSystem.fromCardNumber(cardNumber);

        assertEquals(expected, actual);
    }

    @Test
    void fromCardNumber_whenNumberStartsWith65_returnsDiscover() {
        String cardNumber = "6511457799331234";
        Optional<PaymentSystem> expected = Optional.of(PaymentSystem.DISCOVER);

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
