package dev.andrylat.bankingutils.card;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CardValidator {

    private static final int CARD_NUMBER_LENGTH = 16;

    public ValidationResult validate(String userInput) {
        String cardNumber = normalize(userInput);

        List<ValidationError> errors = new ArrayList<>();

        if (!hasValidLength(cardNumber)) {
            errors.add(ValidationError.INVALID_LENGTH);
        }
        if (!containsOnlyDigits(cardNumber)) {
            errors.add(ValidationError.NON_DIGIT_CHARACTERS);
        }
        if (containsOnlyDigits(cardNumber) && !LuhnChecksum.isValid(cardNumber)) {
            errors.add(ValidationError.INVALID_CHECKSUM);
        }

        Optional<PaymentSystem> foundPaymentSystem = PaymentSystem.fromCardNumber(cardNumber);
        if (foundPaymentSystem.isEmpty()) {
            errors.add(ValidationError.UNKNOWN_PAYMENT_SYSTEM);
        }

        PaymentSystem paymentSystem = foundPaymentSystem.orElse(null);
        return new ValidationResult(paymentSystem, errors);
    }

    private static String normalize(String userInput) {
        return userInput.replace(" ", "");
    }

    private static boolean hasValidLength(String cardNumber) {
        return cardNumber.length() == CARD_NUMBER_LENGTH;
    }

    private static boolean containsOnlyDigits(String cardNumber) {
        for (char c : cardNumber.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
}
