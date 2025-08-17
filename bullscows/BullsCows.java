package bullscows;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class BullsCows {
    private final String secret;
    private final int length;
    private final int symbols;

    public BullsCows(int length, int symbols) {
        this.length = length;
        this.symbols = symbols;
        this.secret = generateSecretCode(length, symbols);

        // Prepare the symbol range message
        StringBuilder mask = new StringBuilder("*".repeat(length));
        String range;
        if (symbols <= 10) {
            range = "(0-" + (char) ('0' + symbols - 1) + ")";
        } else {
            range = "(0-9, a-" + (char) ('a' + symbols - 11) + ")";
        }

        System.out.println("The secret is prepared: " + mask + " " + range + ".");
        System.out.println("Okay, let's start a game!");
    }

    public void play() {
        Scanner sc = new Scanner(System.in);
        int turn = 1;

        while (true) {
            System.out.println("Turn " + turn + ":");
            String guess = sc.next();

            if (guess.length() != length) {
                System.out.println("Error: please enter a " + length + "-symbol guess.");
                continue;
            }

            int bulls = 0, cows = 0;
            for (int i = 0; i < length; i++) {
                if (guess.charAt(i) == secret.charAt(i)) {
                    bulls++;
                } else if (secret.indexOf(guess.charAt(i)) != -1) {
                    cows++;
                }
            }

            // Print grade
            if (bulls == 0 && cows == 0) {
                System.out.println("Grade: None");
            } else if (bulls > 0 && cows == 0) {
                System.out.println("Grade: " + bulls + " bull(s)");
            } else if (bulls == 0 && cows > 0) {
                System.out.println("Grade: " + cows + " cow(s)");
            } else {
                System.out.println("Grade: " + bulls + " bull(s) and " + cows + " cow(s)");
            }

            if (bulls == length) {
                System.out.println("Congratulations! You guessed the secret code.");
                break;
            }

            turn++;
        }
    }

    // Secret code generator (0-9, a-z)
    private static String generateSecretCode(int length, int symbols) {
        String allSymbols = "0123456789abcdefghijklmnopqrstuvwxyz";
        String pool = allSymbols.substring(0, symbols);

        List<Character> chars = new ArrayList<>();
        for (char c : pool.toCharArray()) chars.add(c);
        Collections.shuffle(chars);

        StringBuilder code = new StringBuilder();
        for (int i = 0; i < length; i++) {
            code.append(chars.get(i));
        }
        return code.toString();
    }
}