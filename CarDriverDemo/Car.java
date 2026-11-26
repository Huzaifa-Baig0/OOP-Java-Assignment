package CarDriverDemo;

// import java.util.Arrays;

public class Car implements Cloneable{
    private String model;
    private Driver driver;
    private int[] speedHistory;

    public Car(String model, String driverName, int driverId){
        this.model = model;
        this.driver = new Driver(driverName, driverId);
        this.speedHistory = new int[2];
    }

    public void drive(){
        System.out.println("Car started!");
    }

    public void drive(int speed){
        System.out.println("Drive car at " + speed + "km/hr!");
    }

    @Override 
    public String toString(){
        String info = "";
        info += "Model: " + this.model + "\n" +
                "Driver Details: " + "\n" + driver.toString() + "\n" +
                "Speed History [ "; 
                for (int i = 0; i < this.speedHistory.length; i++) {
                    info += this.speedHistory[i] + " ";
                }
                info += "]";
        return info;
    }

    // @Override 
    // public String toString(){
    //     String info = "";
    //     info += "Model: " + this.model + "\n" +
    //             "Driver Details: " + "\n" + driver.toString() + "\n" +
    //             "Speed History: " + Arrays.toString(this.speedHistory); 
    //     return info;
    // }

    public void setSpeed(int index, int speed){
        if (index < 0 || index >= this.speedHistory.length) {
            throw new ArrayIndexOutOfBoundsException("This index doesn't exist!");
        }
        this.speedHistory[index] = speed;
    }

    public int getSpeed(int index){
        if (index < 0 || index >= this.speedHistory.length) {
            throw new ArrayIndexOutOfBoundsException("This index doesn't exist!");
        }
        return this.speedHistory[index]; 
    }

    public Car clone() throws CloneNotSupportedException{
        return (Car) super.clone();
    }

    public Car deepCopy() throws CloneNotSupportedException{
        Car cloned = (Car) super.clone();
        cloned.speedHistory = this.speedHistory.clone();
        cloned.driver = new Driver(this.driver);
        return cloned;
    }

}   