package dev.andrylat.bankingutils.card;

import java.util.ArrayList;
import java.util.List;

public class CardValidator {

    private static final int CARD_NUMBER_LENGTH = 16;

    public ValidationResult validate(String userInput) {
        String cardNumber = userInput.replace(" ", "");
        List<ValidationError> errors = new ArrayList<>();
        if (cardNumber.length() != CARD_NUMBER_LENGTH) {
            errors.add(ValidationError.INVALID_LENGTH);
        }

        return new ValidationResult(null, errors);   // TODO: determine payment system (slice 3)
    }
}
