package Inheritance;

public class Main {
    public static void main(String[] args) {
        Pony pony = new Pony();
        pony.walk();
        pony.legs();
        pony.baby();

        Chicken c = new Chicken();
        c.walk();
        c.legs();
    }
}
