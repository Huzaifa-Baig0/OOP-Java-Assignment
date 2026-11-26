package Week04.VectorDemo;

public class Vector {
    private double a;
    private double b;

    public Vector(){
        this.a = 0.0;
        this.b = 0.0;
    }

    public Vector(double a, double b){
        this.a = a;
        this.b = b;
    }

    public Vector(Vector other){
        this.a = other.a;
        this.b = other.b;
    }

    public double getA(){
        return this.a;
    }

    public double getB(){
        return this.b;
    }

    @Override 
    public String toString(){
        if (b < 0) {
            return "v = " + a + "i - " + (-b) + "j"; 
        }
        return "v = " + a + "i + " + b + "j"; 
    }

    public double getMagnitude(){
        return Math.sqrt(this.a*this.a + this.b*this.b);
    }

    public double dotProduct(Vector other){
        if(other == null){
            return 0.0;
        }
        return (this.a*other.a) + (this.b*other.b);
    }

    public double crossProduct(Vector other){
        if (other == null) {
            return 0.0;
        }
        return (this.a*other.b) - (this.b*other.a);
    }

    public boolean isPerpendicular(Vector other){
        if (other == null) {
            return false;
        }
        return this.dotProduct(other) == 0;
    }

    public boolean isParallel(Vector other){
        if (other == null) {
            return false;
        }
        return this.crossProduct(other) == 0;
    }

    public double angleBetween(Vector other){
        if (other == null){
            return 0.0;
        }
        if (this.getMagnitude() == 0 || other.getMagnitude() == 0) {
            return 0.0;
        }
        double num = this.dotProduct(other);
        double den = this.getMagnitude()*other.getMagnitude();
        return Math.toDegrees(Math.acos(num / den));
    }

    public Vector unitVector(){
        if (this.getMagnitude() == 0) {
            return new Vector(0,0);
        }
        return new Vector(this.a / this.getMagnitude(), this.b / this.getMagnitude());
    }

    public Vector projectionOn(Vector other){
        if(other == null || other.getMagnitude() == 0){
            return new Vector(0, 0);
        }
        double k = this.dotProduct(other) / ((other.a * other.a) + (other.b * other.b));
        double a1 = k * other.a;
        double b1 = k * other.b;
        return new Vector(a1,b1);
    }

    public boolean equals(Vector other){
        if(other == null){
            return false;
        }
        if(this == other){
            return true;
        }
        return (this.a == other.a) && (this.b == other.b);
    }

}