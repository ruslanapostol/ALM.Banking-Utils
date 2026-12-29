package dev.andrylat.bankingutils.card;

import java.util.List;
import java.util.Optional;

public enum PaymentSystem {
    VISA("4"),
    MASTERCARD("51", "52", "53", "54", "55");

    private final List<String> prefixes;

    PaymentSystem(String... prefixes) {
        this.prefixes = List.of(prefixes);
    }

    public static Optional<PaymentSystem> fromCardNumber(String cardNumber) {
        for (PaymentSystem paymentSystem : values()) {
            for (String prefix : paymentSystem.prefixes) {
                if (cardNumber.startsWith(prefix)) {
                    return Optional.of(paymentSystem);
                }
            }
        }
        return Optional.empty();
    }
}
