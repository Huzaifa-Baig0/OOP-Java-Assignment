package DiceGameDemo;

public class Player{
    private String name;
    private Dice[] dice;
    private int total;

    public Player(String name, int count, int sides){
        if (count <= 0) {
            throw new IllegalArgumentException("Count must not be equal to or less than 0!");
        }
        this.name = name;
        this.total = 0;
        this.dice = new Dice[count];
        for(int i = 0; i < this.dice.length; i++){
            this.dice[i] = new Dice(sides);
        }
    }

    public String getName(){
        return this.name;
    }

    public int getTotal(){
        return this.total;
    }

    @Override 
    public String toString(){
        String info = "";
        info += "Name: "+ this.name + "\n" +
                "Total: " + this.total + "\n";
                for(int i = 0; i < this.dice.length; i++){
                    info += "Dice " + (i + 1) + ": " + this.dice[i] + "\n";
                } 
        return info;
    } 

    public void roll(){
        this.total = 0;
        for(int i = 0; i < this.dice.length; i++){
            this.total += this.dice[i].roll();
        }
    }

    public void roll(int index){
        if (index < 0 || index >= this.dice.length) {
            throw new IllegalArgumentException("Please enter a valid index!");
        }
        this.total -= this.dice[index].getValue();
        this.total += this.dice[index].roll();
    }

    // public void cheatRoll(){
    //     int minIndex = 0;
    //     for(int i = 1; i < this.dice.length; i++){
    //         if(this.dice[i].getValue() < this.dice[minIndex].getValue()){
    //             minIndex = i;
    //         }
    //     }
    //     this.roll(minIndex);
    // }

    public void cheatRoll(){
        int minIndex = 0;
        for(int i = 1; i < this.dice.length; i++){
            if (this.dice[i].getValue() < this.dice[minIndex].getValue()) {
                minIndex = i;
            }
        }
        int target = this.dice[minIndex].getSides();
        this.total -= this.dice[minIndex].getValue();
        int attemps = 0;
        do{
            attemps++;
        } while(this.dice[minIndex].roll() != target);
        this.total += target;
        System.out.println("Die at index " + minIndex + " reached max value " + target + " in " + attemps +  " rolls!");
    }

    public void cheatRoll2(){
        int minIndex = 0;
            for(int i = 1; i < this.dice.length; i++){
                if(this.dice[i].getValue() < this.dice[minIndex].getValue()){
                    minIndex = i;
                }
            }
        int oldValue = this.dice[minIndex].getValue();
            if (oldValue == this.dice[minIndex].getSides()) {
                System.out.println("Dice is already at max number");
                return;
            }
        this.total -= oldValue;
        int attempts = 0;
        do{
            attempts++;
        }while(this.dice[minIndex].roll() <= oldValue);
        this.total += this.dice[minIndex].getValue();
        System.out.println("Die at index " + minIndex + " improved from " + oldValue + " to " + this.dice[minIndex].getValue() + " in " + attempts + " rolls!");
    }


}