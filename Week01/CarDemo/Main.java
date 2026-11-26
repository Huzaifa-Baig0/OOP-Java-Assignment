package Week01.CarDemo;

public class Main {

    public static void main(String args[]){
        Car bmw = new Car();
        Car tesla = new Car();

        bmw.setDetails("BMW","Black");
        tesla.setDetails("Tesla","White");

        // bmw.startEngine();
        // tesla.startEngine();

        // bmw.displayState();
        // tesla.displayState();

        // bmw.stopEngine();
        // bmw.displayState();

        // bmw.startEngine();
        
        // bmw.accelerate(40);
        // bmw.accelerate(100);
        // bmw.accelerate(80);
        // bmw.accelerate(50);
        // bmw.accelerate(50);
        // // bmw.accelerate(70);

        // // tesla.startEngine();
        // // tesla.accelerate(170);

        // bmw.brake(90);
        // bmw.brake(90);
        // bmw.brake(80);
        // bmw.brake(20);
        // bmw.brake(20);
        
        // bmw.refuel(40);
        // bmw.stopEngine();
        // bmw.refuel(40);
        // bmw.refuel(30);
        // bmw.refuel(-70);
        // bmw.refuel(30);
        
        bmw.stopEngine();
        bmw.refuel(80);
        bmw.startEngine();
        bmw.accelerate(100);
        bmw.turboMode();
        bmw.turboMode();
        bmw.turboMode();
        bmw.turboMode();
        bmw.turboMode();
    }
}
