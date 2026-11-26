package DiceGameDemo;

public class Main {
    public static void main(String[] args) {
        // Dice dice = new Dice(6);
        // dice.roll();
        // System.out.println(dice.roll());
        // System.out.println(dice.getSides());
        // System.out.println(dice.getValue());
        // System.out.println(dice);

        Player p1 = new Player("Huz", 2, 6);
        p1.roll();
        // p1.cheatRoll();
        // System.out.println(p1);
        // System.out.println(p1.getTotal());
        // p1.roll(0);
        // System.out.println(p1.getTotal());
        p1.cheatRoll2();
        System.out.println(p1);
    }
}
