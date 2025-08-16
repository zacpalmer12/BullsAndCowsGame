package bullscows;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please, enter the secret code's length:");
        int n = sc.nextInt(); // number of digits

        if (n > 10) {
            System.out.println("Error: can't generate a secret number with a length of " + n + " because there aren't enough unique digits.");
            return;
        }

        bullscows.BullsCows game = new bullscows.BullsCows(n);
        game.play();
    }
}