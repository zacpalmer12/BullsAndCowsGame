package bullscows;

import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;

class BullsCows {
    private final int[] secret;

    public BullsCows(int length) {
        String secretStr = generateSecretCode(length);
        this.secret = new int[length];
        for (int i = 0; i < length; i++) {
            secret[i] = Character.getNumericValue(secretStr.charAt(i));
        }
    }

    public void play() {
        Scanner sc = new Scanner(System.in);
        int n = secret.length;

        while (true) {
            System.out.print("Enter your guess: ");
            String guessStr = sc.next();

            if (guessStr.length() != n) {
                System.out.println("Please enter a " + n + "-digit number.");
                continue;
            }

            int[] digits = new int[n];
            for (int i = 0; i < n; i++) {
                digits[i] = Character.getNumericValue(guessStr.charAt(i));
            }

            int bulls = 0;
            int cows = 0;

            // Count bulls and cows
            for (int i = 0; i < n; i++) {
                if (digits[i] == secret[i]) {
                    bulls++;
                } else {
                    for (int j = 0; j < n; j++) {
                        if (digits[i] == secret[j]) {
                            cows++;
                        }
                    }
                }
            }

            // Print grade
            if (bulls == 0 && cows == 0) {
                System.out.println("Grade: None.");
            } else if (cows == 0) {
                System.out.println("Grade: " + bulls + " bull(s).");
            } else if (bulls == 0) {
                System.out.println("Grade: " + cows + " cow(s).");
            } else {
                System.out.println("Grade: " + bulls + " bull(s) and " + cows + " cow(s).");
            }

            // Win condition
            if (bulls == n) {
                System.out.println("Congratulations! You guessed the secret code.");
                break;
            }
        }
    }

    // --- Secret code generator using Random ---
    private static String generateSecretCode(int length) {
        if (length > 10) {
            throw new IllegalArgumentException("Can't generate more than 10 unique digits.");
        }

        Random random = new Random();
        HashSet<Integer> used = new HashSet<>();
        StringBuilder code = new StringBuilder();

        // first digit: cannot be 0
        int firstDigit;
        do {
            firstDigit = random.nextInt(10); // 0–9
        } while (firstDigit == 0);
        code.append(firstDigit);
        used.add(firstDigit);

        // remaining digits
        while (code.length() < length) {
            int digit = random.nextInt(10);
            if (!used.contains(digit)) {
                code.append(digit);
                used.add(digit);
            }
        }

        return code.toString();
    }
}
