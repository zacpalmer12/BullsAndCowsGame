import java.util.Scanner;

class BullsCows {
    private final int[] secret;

    public BullsCows(int[] secret) {
        this.secret = secret;
    }

    public void play() {
        Scanner sc = new Scanner(System.in);
        int n = secret.length;

        while (true) {
            System.out.print("Enter your guess: ");
            int guess = sc.nextInt();

            // Convert guess to int[]
            String guessStr = String.valueOf(guess);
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

            // Check win condition
            if (bulls == n) {
                System.out.println("Congratulations! You guessed the secret code.");
                break;
            }
        }
    }
}