package dev.andrylat.bankingutils.card;

public enum ValidationError {
    INVALID_LENGTH("Length should be " + CardValidator.CARD_NUMBER_LENGTH + " symbols"),
    NON_DIGIT_CHARACTERS("Number should contain only digits"),
    UNKNOWN_PAYMENT_SYSTEM("Payment System can't be determined"),
    INVALID_CHECKSUM("Checksum is invalid");

    private final String message;

    ValidationError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
