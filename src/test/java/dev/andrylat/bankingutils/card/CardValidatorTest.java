package dev.andrylat.bankingutils.card;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CardValidatorTest {

    private final CardValidator validator = new CardValidator();

    @Nested
    class LengthRule {

        @Test
        void validate_whenNumberIsTooShort_returnsInvalidLengthError() {
            String userInput = "43211234123412";

            ValidationResult actual = validator.validate(userInput);

            assertTrue(actual.errors().contains(ValidationError.INVALID_LENGTH));
        }

        @Test
        void validate_whenNumberIsTooLong_returnsInvalidLengthError() {
            String userInput = "51231234123423456";

            ValidationResult actual = validator.validate(userInput);

            assertTrue(actual.errors().contains(ValidationError.INVALID_LENGTH));
        }

        @Test
        void validate_whenNumberContainsSpaces_doesNotReturnInvalidLengthError() {
            String userInput = "5523 3456 3456 6753";

            ValidationResult actual = validator.validate(userInput);

            assertFalse(actual.errors().contains(ValidationError.INVALID_LENGTH));
        }

    }

    @Nested
    class DigitsRule {

        @Test
        void validate_whenNumberContainsLetter_returnsNonDigitCharactersError() {
            String userInput = "5212 q345 1234 1234";

            ValidationResult actual = validator.validate(userInput);

            assertTrue(actual.errors().contains(ValidationError.NON_DIGIT_CHARACTERS));
        }

        @Test
        void validate_whenNumberContainsDigitsOnly_doesNotReturnNonDigitCharactersError() {
            String userInput = "5312 1234 2345 9877";

            ValidationResult actual = validator.validate(userInput);

            assertFalse(actual.errors().contains(ValidationError.NON_DIGIT_CHARACTERS));
        }
    }

    @Nested
    class PaymentSystemRule {

        @Test
        void validate_whenNumberStartsWithUnknownPrefix_returnsUnknownPaymentSystemError() {
            String userInput = "6612 3333 1234 5487";

            ValidationResult actual = validator.validate(userInput);

            assertTrue(actual.errors().contains(ValidationError.UNKNOWN_PAYMENT_SYSTEM));
        }

        @Test
        void validate_whenNumberStartsWithUnknownPrefixAndCorrectChecksum_returnsOnlyUnknownPaymentSystemError() {
            String userInput = "1111 1111 1111 1117";

            ValidationResult actual = validator.validate(userInput);

            assertEquals(List.of(ValidationError.UNKNOWN_PAYMENT_SYSTEM), actual.errors());
        }

        @Test
        void validate_whenNumberStartsWith4_returnsVisa() {
            String userInput = "4123 5123 6123 7821";
            PaymentSystem expected = PaymentSystem.VISA;

            ValidationResult actual = validator.validate(userInput);

            assertEquals(expected, actual.paymentSystem());
        }
    }

    @Nested
    class ChecksumRule {

        @Test
        void validate_whenChecksumIsWrong_returnsInvalidChecksumError() {
            String userInput = "4111 1111 1111 1112";

            ValidationResult actual = validator.validate(userInput);

            assertTrue(actual.errors().contains(ValidationError.INVALID_CHECKSUM));
        }

    }

    @Nested
    class TaskExamples {

        @Test
        void validate_whenNumberIsValid_returnsVisaAndNoErrors() {
            String userInput = "4111 1111 1111 1111";
            ValidationResult expected = new ValidationResult(PaymentSystem.VISA, List.of());

            ValidationResult actual = validator.validate(userInput);

            assertEquals(expected, actual);
        }

        @Test
        void validate_whenNumberIsShortWithLettersAndUnknownPrefix_returnsAllErrors() {
            String userInput = "1234xzyq1111";
            ValidationResult expected = new ValidationResult(
                    null,
                    List.of(
                            ValidationError.INVALID_LENGTH,
                            ValidationError.NON_DIGIT_CHARACTERS,
                            ValidationError.UNKNOWN_PAYMENT_SYSTEM)
            );

            ValidationResult actual = validator.validate(userInput);

            assertEquals(expected, actual);

        }
    }

    @Test
    void validate_whenArrayOfCardNumbers_returnsExpectedErrors() {
        String[] cardNumbers = {"4111 1111 1111 1111", "4111 1111 1111 1112", "1111 1111 1111 1117"};
        ValidationError[][] expectedErrors = {{}, {ValidationError.INVALID_CHECKSUM}, {ValidationError.UNKNOWN_PAYMENT_SYSTEM}};

        for (int i = 0; i < cardNumbers.length; i++) {
            ValidationResult actual = validator.validate(cardNumbers[i]);
            assertEquals(List.of(expectedErrors[i]), actual.errors());
        }
    }

}
