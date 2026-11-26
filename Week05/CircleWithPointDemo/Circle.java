package Week05.CircleWithPointDemo;
import Week02.PointDemo.*;

public class Circle implements Cloneable{
    private Point center;
    private double radius;

    public Circle(){
        this.center = new Point();
        this.radius = 1.0;
    }

    public Circle(Point center, double radius){
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must greater than 0!");
        }
        this.center = new Point(center);
        this.radius = radius;
    }

    public void set(Point center, double radius){
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must greater than 0!");
        }
        this.center = new Point(center);
        this.radius = radius;
    }

    public Point getCenter(){
        return new Point(this.center);
    }

    public double getRadius(){
        return this.radius;
    }

    @Override 
    public String toString(){
        return "Center = " + this.center + ", Radius = " + this.radius;
    }

    public double getArea(){
        return Math.PI * (this.radius * this.radius);
    }

    public double getCircumference(){
        return 2 * Math.PI * this.radius;
    }

    public boolean contains(Point p){
        if (p == null) {
            throw new IllegalArgumentException();
        }
        return this.center.distanceTo(p) <= this.radius;
    }

    public double distanceFrom(Circle other){
        if (other == null) {
            throw new IllegalArgumentException();
        }
        return this.center.distanceTo(other.center);
    }

    public boolean intersect(Circle other){
        if (other == null) {
            throw new IllegalArgumentException();
        }
        return distanceFrom(other) <= (this.radius + other.radius);
    }
 
    @Override 
    public boolean equals(Object obj){
        if (obj == null || !(obj instanceof Circle)) {
            return false;
        }
        Circle other = (Circle) obj;
        return this.center.equals(other.center) && this.radius == other.radius;
    }

    public void moveCenter(int x, int y){
        this.center.set(x, y);
    }

    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }

    public Circle deepCopy() throws CloneNotSupportedException{
        Circle cloned = (Circle) super.clone();
        cloned.center = new Point(this.center);
        return cloned;
    }

}