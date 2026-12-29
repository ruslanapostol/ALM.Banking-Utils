package dev.andrylat.bankingutils;

import dev.andrylat.bankingutils.card.CardValidator;
import dev.andrylat.bankingutils.card.ValidationError;
import dev.andrylat.bankingutils.card.ValidationResult;

import java.util.Scanner;

public class BankingUtilsApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CardValidator cardValidator = new CardValidator();

        while (true) {
            System.out.println("Hi! Please type in your card number for validation, or \"exit\" to quit:");

            String cardNumber = scanner.nextLine();
            if (cardNumber.equalsIgnoreCase("exit")) {
                break;
            }
            ValidationResult validation = cardValidator.validate(cardNumber);

            if (validation.isValid()) {
                System.out.println("Card is valid. Payment System is \"" + validation.paymentSystem() + "\".");
            } else {
                System.out.println("Card number is invalid.");
                System.out.println("Errors:");
                for (ValidationError error : validation.errors()) {
                    System.out.println("-> " + error.getMessage());
                }
            }
        }
    }
}
