package dev.andrylat.bankingutils.card;

public class LuhnChecksum {

    public static boolean isValid(String cardNumber) {
        int position = 0;
        int sum = 0;

        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            char digit = cardNumber.charAt(i);
            int numericValue = Character.getNumericValue(digit);

            if (position % 2 != 0) {
                numericValue *= 2;
                if (numericValue > 9) {
                    numericValue -= 9;
                }
            }
            position++;
            sum += numericValue;
        }

        return sum % 10 == 0;
    }
}
