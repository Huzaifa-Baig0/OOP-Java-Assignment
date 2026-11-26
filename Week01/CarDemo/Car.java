package Week01.CarDemo;

public class Car {
    private String brand;
    private String color;
    private int speed;
    private boolean engineOn;
    private double fuelLevel;
    private int gear;

    public Car(){
        this.brand = "Unknown";
        this.color = "Unpainted";
        this.speed = 0;
        this.engineOn = false;
        this.fuelLevel = 10;
        this.gear = 0;
    }

    public void setDetails(String brand, String color){
        this.brand = brand;
        this.color = color;
    }

    public void startEngine(){
        this.engineOn = true;
        System.out.println(this.brand + " Engine Started!!");
    }

    public void stopEngine(){
        this.speed = 0;
        this.engineOn = false;
        System.out.println(this.brand + " Engine Stopped!!");
    }

    public void displayState(){
        System.out.println("Brand: " + this.brand);
        System.out.println("Color: " + this.color);
        System.out.println("Speed: " + this.speed);
        System.out.println("EngineOn: " + this.engineOn);
        System.out.println("Fuel Level: " + this.fuelLevel);
        System.out.println("Gear: " + this.gear);
    }

    public void accelerate(int amount){
        if(this.engineOn == true && this.fuelLevel > 0){
            this.speed += amount;
            this.fuelLevel -= 2;

            if(this.speed > 0 && this.speed <= 50){
                this.gear = 1;
                System.out.println("Gear: " + this.gear + " - Speed: " + this.speed + " - Fuel Level: " + this.fuelLevel);
            }
            else if(this.speed > 50 && this.speed <= 100){
                this.gear = 2;
                System.out.println("Gear: " + this.gear + " - Speed: " + this.speed + " - Fuel Level: " + this.fuelLevel);
            }
            else if(this.speed > 100 && this.speed <= 150){
                this.gear = 3;
                System.out.println("Gear: " + this.gear + " - Speed: " + this.speed + " - Fuel Level: " + this.fuelLevel);
            }
            else if(this.speed > 150 && this.speed <= 200){
                this.gear = 4;
                System.out.println("Gear: " + this.gear + " - Speed: " + this.speed + " - Fuel Level: " + this.fuelLevel);
            }
            else if(this.speed > 200 && this.speed <= 300){
                this.gear = 5;
                System.out.println("Gear: " + this.gear + " - Speed: " + this.speed + " - Fuel Level: " + this.fuelLevel);
            }
            else if(this.speed > 300){
                this.speed = 300;
                System.out.println("Gear: " + this.gear + " - Speed: " + this.speed + " - Fuel Level: " + this.fuelLevel);
                System.out.println("You have the maximum speed!");
            }
        }
    }

    public void brake(int amount){
        if(this.speed != 0){
            this.speed -= amount;
            this.fuelLevel -= 0.5;
            
            if(this.fuelLevel <= 0){
                this.fuelLevel = 0;
                this.engineOn = false;
                this.speed = 0;
                this.gear = 0;

                System.out.println("Fuel Empty! Please refuel your vehicle");
                return;
            }
        
            if(this.speed <= 0){
                this.speed = 0;
                this.gear = 0;
            }
            else if(this.speed <= 50){
                this.gear = 1;
            }
            else if(this.speed <= 100){
                this.gear = 2;
            }
            else if(this.speed <= 150){
                this.gear = 3;
            }
            else if(this.speed <= 200){
                this.gear = 4;
            }
            
            System.out.println("Gear: " + this.gear + " - Speed: " + this.speed + " - Fuel Level: " + this.fuelLevel);
        }
    }
    
    public void refuel(double litres){
        if(this.engineOn == true){
            System.out.println("Cannot refuel while engine is running!");
            return;
        }
        else if(this.engineOn == false && litres > 0){
            this.fuelLevel += litres;

            if(this.fuelLevel > 100){
                this.fuelLevel = 100;
                System.out.println("Fuel Level: " + this.fuelLevel);
                System.out.println("Tank is full!");
                return;
            }
        }
        System.out.println("Fuel Level: " + this.fuelLevel);
    }
    
    public void turboMode(){
        if(this.engineOn == false){
            System.out.println("Cannot activate Turbo Mode, engine is off!");
            return;
        }
        else if(this.engineOn == true){

            if(this.speed < 50 || this.fuelLevel < 20){
                System.out.println("Speed or Fuel too low to activate Turbo Mode!");
                return;
            }
            else if(this.speed >= 300){
                this.speed = 300;
                System.out.println("Max Speed reached: " + this.speed + " - Fuel Level: " + this.fuelLevel);
                return;
            }
            else if(this.speed >= 50 && this.fuelLevel >= 20){
            this.speed += 50;
            this.fuelLevel -= 15;
            System.out.println("Speed: " + this.speed + " - Fuel Level: " + this.fuelLevel);
            }   
        }
    }

}