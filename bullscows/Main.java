package bullscows;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Input the length of the secret code:");
        int length = sc.nextInt();

        System.out.println("Input the number of possible symbols in the code:");
        int symbols = sc.nextInt();

        if (length > symbols) {
            System.out.println("Error: it's not possible to generate a code of length " + length +
                    " with " + symbols + " unique symbols.");
            return;
        }
        if (symbols > 36) {
            System.out.println("Error: maximum number of possible symbols is 36.");
            return;
        }

        BullsCows game = new BullsCows(length, symbols);
        game.play();
    }
}