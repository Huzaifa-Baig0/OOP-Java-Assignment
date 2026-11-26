package Abstraction;

abstract class Animal {
    abstract void walk();
}

class Horse extends Animal{
    public void walk(){
        System.out.println("Animal");
    }

    public static void main(String[] args) {
        Animal a = new Horse() ;
        a.walk();
    }
}


