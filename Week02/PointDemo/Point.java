package Week02.PointDemo;

public class Point {
    private double x;
    private double y;

    public Point(){
        this.x = 0.0;
        this.y = 0.0;
    }

    public Point(double x, double  y){
        this.x = x;
        this.y = y;
    }

    public Point(Point other){
        this.x = other.x;
        this.y = other.y;
    }

    public void set(double x, double y){
        this.x = x;
        this.y = y;
    }

    public double getX(){
        return this.x;
    }

    public double getY(){
        return this.y;
    }

    @Override 
    public String toString(){
        return "(" + this.x + "," + this.y + ")";
    }

    public Point add(Point other){
        return new Point(this.x + other.x, this.y + other.y);
    }

    public Point subtract(Point other){
        return new Point(this.x - other.x, this.y - other.y);
    }

    public double distanceTo(Point other){
        return Math.sqrt((other.x - this.x)*(other.x - this.x) + (other.y - this.y)*(other.y - this.y));
    }

    public double distanceFromOrigin(){
        return Math.sqrt((this.x*this.x) + (this.y*this.y));
    }
    
    public boolean equals(Point other){
            return other != null && this.x == other.x && this.y == other.y;
    }

}