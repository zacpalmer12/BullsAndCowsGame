
public class Main {
    public static void main(String[] args) {
        int[] secret = {9, 3, 0, 5};  // secret code
        BullsCows game = new BullsCows(secret);
        game.play();
    }
}
