package bullscows;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int length = 0;
        int symbols = 0;

        // Read secret code length safely
        System.out.println("Input the length of the secret code:");
        try {
            length = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Error: \"" + sc.nextLine() + "\" isn't a valid number.");
            return;
        }

        // Read number of possible symbols safely
        System.out.println("Input the number of possible symbols in the code:");
        try {
            symbols = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Error: \"" + sc.nextLine() + "\" isn't a valid number.");
            return;
        }

        if (length <= 0) {
            System.out.println("Error: the length of the secret code must be greater than 0.");
            return;
        }

        if (symbols <= 0) {
            System.out.println("Error: the number of possible symbols must be greater than 0.");
            return;
        }

        // Validate input
        if (length > symbols) {
            System.out.println("Error: it's not possible to generate a code of length " + length +
                    " with " + symbols + " unique symbols.");
            return;
        }
        if (symbols > 36) {
            System.out.println("Error: maximum number of possible symbols is 36 (0-9, a-z).");
            return;
        }


        // Start game
        BullsCows game = new BullsCows(length, symbols);
        game.play();
    }
}
