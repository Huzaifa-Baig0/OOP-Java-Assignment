package Week02.TriangleDemo;

public class Triangle {
    private double sideA;
    private double sideB;
    private double sideC;
    private static int count = 0;

    public Triangle(){
        this.sideA = 1.0;
        this.sideB = 1.0;
        this.sideC = 1.0;
        count++;
    }

    public Triangle(double x){
        this.sideA = x;
        this.sideB = x;
        this.sideC = x;
        count++;
    }

    public Triangle(double x, double y){
        this.sideA = x;
        this.sideB = x;
        this.sideC = y;
        count++;
    }

    public Triangle(double x, double y, double z){
        this.sideA = x;
        this.sideB = y;
        this.sideC = z;
        count++;
    }

    public Triangle(Triangle other){
        this.sideA = other.sideA;
        this.sideB = other.sideB;
        this.sideC = other.sideC;
        count++;
    }

    public static int objectCount(){
        return count;
    }

    public double perimeter(){
        return this.sideA + this.sideB + this.sideC;
    }

    @Override 
    public String toString(){
        return "Side A = " + this.sideA + "\n" + "Side B = " + this.sideB + "\n" + "Side C = " + this.sideC;  
    }

    public boolean isRightAngled(){
        if(this.sideA*this.sideA == this.sideB*this.sideB + this.sideC*this.sideC || this.sideB*this.sideB == this.sideA*this.sideA + this.sideC*this.sideC || this.sideC*this.sideC == this.sideA*this.sideA + this.sideB*this.sideB){
            return true;
        }
        else{
            return false;
        }
    }

}
