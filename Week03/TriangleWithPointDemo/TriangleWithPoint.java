package Week03.TriangleWithPointDemo; 
import Week02.PointDemo.*;

public class TriangleWithPoint {
    private Point pointA;
    private Point pointB;
    private Point pointC;

    public TriangleWithPoint(Point a, Point b, Point c){
        this.pointA = new Point(a);
        this.pointB = new Point(b);
        this.pointC = new Point(c);
    }

    public TriangleWithPoint(TriangleWithPoint other){
        this.pointA = new Point(other.pointA);
        this.pointB = new Point(other.pointB);
        this.pointC = new Point(other.pointC);
    }

    public Point getPointA(){
        return new Point(this.pointA);
    }

    public Point getPointB(){
        return new Point(this.pointB);
    }

    public Point getPointC(){
        return new Point(this.pointC);
    }

    public static boolean isValid(Point a, Point b, Point c){
        return a.getX()*((b.getY())-(c.getY()))+b.getX()*((c.getY())-(a.getY()))+c.getX()*((a.getY())-(b.getY())) != 0;
    }

    @Override 
    public String toString(){
        return  "Triangle [ " + this.pointA + " , " + this.pointB + " , " + this.pointC + " ]";
    }

    public Point getCentroid(){
        return new Point((this.pointA.getX()+this.pointB.getX()+this.pointC.getX())/3,(this.pointA.getY()+this.pointB.getY()+this.pointC.getY())/3);
    }

    public double perimeter(){
        return this.pointA.distanceTo(this.pointB) + this.pointB.distanceTo(this.pointC) + this.pointC.distanceTo(this.pointA);
    }

    public double area(){
        double s = perimeter()/2;
        return Math.sqrt(s*(s - this.pointB.distanceTo(this.pointC))*(s - this.pointA.distanceTo(this.pointC))*(s - this.pointA.distanceTo(this.pointB)));
    }
}   
