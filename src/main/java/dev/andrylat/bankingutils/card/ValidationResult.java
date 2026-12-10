package dev.andrylat.bankingutils.card;

import java.util.List;

public record ValidationResult(PaymentSystem paymentSystem, List<ValidationError> errors) {

    public ValidationResult {
        errors = List.copyOf(errors);
    }

    public boolean isValid() {
        return errors.isEmpty();
    }
}
