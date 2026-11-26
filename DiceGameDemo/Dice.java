package DiceGameDemo;
import java.util.Random;

public class Dice{
    private int sides;
    private int value;
    private static final Random random = new Random();

    public Dice(int sides){
        if (sides < 2) {
            throw new IllegalArgumentException("Sides cannot be less than 2!");
        }
        this.sides = sides;
        this.value = 0;
    }

    public int getSides(){
        return this.sides;
    }

    public int getValue(){
        return this.value;
    }

    @Override 
    public String toString(){
        return "Sides are " + this.sides + " & value is " + this.value;
    }

    public int roll(){
    this.value = random.nextInt(1, this.sides + 1);
    return this.value;
    }

    // public int roll(){
    //     this.value = (int)(Math.random()*this.sides) + 1;
    //     return this.value;
    // }

}