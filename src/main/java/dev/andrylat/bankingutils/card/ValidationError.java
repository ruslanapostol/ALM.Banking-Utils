package dev.andrylat.bankingutils.card;

public enum ValidationError {
    INVALID_LENGTH("Length should be 16 symbols"),
    NON_DIGIT_CHARACTERS("Number should contain only digits"),
    UNKNOWN_PAYMENT_SYSTEM("Payment System can't be determined"),
    INVALID_CHECKSUM("system unknown");

    private final String message;

    ValidationError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
