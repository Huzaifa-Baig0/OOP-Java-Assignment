package Inheritance;

class Animal{
    public void walk(){
        System.out.println("Animal can walk");
    }

    // private void fly(){
    //     System.out.println("Animal cannot fly");
    // }
}

class Horse extends Animal{
    public void legs(){
        System.out.println("Horse have 4 legs");
    }
}

class Pony extends Horse{
    public void baby(){
        System.out.println("Baby of Horse");
    }
}

class Chicken extends Animal{
    public void legs(){
        System.out.println("Chicken have 2 legs");
    }
}

