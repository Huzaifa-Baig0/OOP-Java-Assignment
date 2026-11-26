package Week04.LineWithPointDemo;
import Week02.PointDemo.*;

public class Line{
    private Point start;
    private Point end;

    public Line(){
        this.start = new Point(0,0);
        this.end = new Point(1,1);
    }

    public Line(Point p1, Point p2){
        if(p1 == null || p2 == null){
            System.out.println("Points cannot be null. Setting to default!");
            this.start = new Point(0,0);
            this.end = new Point(1,1);
        }
        else{
            this.start = new Point(p1);
            this.end = new Point(p2);
        }
    }

    public Line(Line other){
        this.start = new Point(other.start);
        this.end = new Point(other.end);
    }

    public Point getStart(){
        return new Point(this.start);
    }

    public Point getEnd(){
        return new Point(this.end);
    }

    @Override 
    public String toString(){
        return "[" + this.start + " -> " + this.end + "]";
    }

    public double getLength(){
        double a = (this.end.getX() - this.start.getX());
        double b = (this.end.getY() - this.start.getY());
        return Math.sqrt(a*a + b*b);
    }

    public boolean isVertical(){
        return this.start.getX() == this.end.getX();
    }

    public boolean isHorizontal(){
        return this.start.getY() == this.end.getY();
    }

    public double getSlope(){
        if(this.start.getX() == this.end.getX()){
            throw new ArithmeticException("Slope cannot be infinity");
        }
        else{
            double m = (this.end.getY() - this.start.getY()) / (this.end.getX() - this.start.getX());
            return m; 
        }
    }

    public boolean isParallel(Line other){
        if(other == null){
            return false;
        }
        else if(this.isVertical() && other.isVertical()){
            return true;
        }
       else if(this.isVertical() || other.isVertical()){
            return false;
        }
        return this.getSlope() == other.getSlope();
    }

    public boolean equals(Line other){
        if(other == null){
            return false;
        }
        else if (this == other) {
            return true;
        }
        return (this.start.equals(other.start) && this.end.equals(other.end)) || (this.start.equals(other.end) && this.end.equals(other.start));
    }

    public String getEquation(){
        if(isVertical()){
            return "x = " + this.start.getX();
        }
        double m = this.getSlope();
        double c = this.start.getY() - (m*this.start.getX());
        if(c > 0){
            return "y = " + m + "x + " + c;
        }
        else if (c < 0) {
            return "y = " + m + "x - " + (-c);
        }
        else{
            return "y = " + m + "x";
        }
    }

    // public Point getIntersection(Line other){
    //     if (other == null) {
    //         return null;
    //     }
    //     else if (this.isParallel(other)) {
    //         System.out.println("Both lines are Parallel!");
    //         return null;
    //     }
    //     double m1 = this.getSlope(); 
    //     double m2 = other.getSlope();
    //     double c1 = this.start.getY() - (m1*this.start.getX());
    //     double c2 = other.start.getY() - (m2*other.start.getX());
    //     double x = (c2 - c1) / (m1 - m2);
    //     double y = m1*x + c1;
    //     if (this.isVertical()) {
    //         x = this.start.getX();
    //         y = m2*x + c2;
    //     }
    //     else if (other.isVertical()) {
    //         x = other.start.getX();
    //         y = m1*x + c1;
    //     }
    //     return new Point(x,y);
    // }




    // public Point getIntersection(Line other){
    //     if(other == null){
    //         return null;
    //     }
    //     else if(this.isParallel(other)){
    //         System.out.println("Both Lines are parallel!");
    //         return null;
    //     }
    //     double m1;
    //     double m2;
    //     double c1;
    //     double c2;
    //     double x;
    //     double y;
    //     if(this.isVertical()){
    //         x = this.start.getX();
    //         m2 = other.getSlope();
    //         c2 = other.start.getY() - (m2*other.start.getX());
    //         y = m2*x + c2;
    //         return new Point(x,y);
    //     }
    //     else if(other.isVertical()){
    //         x = other.start.getX();
    //         m1 = this.getSlope();
    //         c1 = this.start.getY() - (m1*this.start.getX());
    //         y = m1*x + c1;
    //         return new Point(x,y);
    //     }
    //     m1 = this.getSlope();
    //     m2 = other.getSlope();
    //     c1 = this.start.getY() - (m1*this.start.getX());
    //     c2 = other.start.getY() - (m2*other.start.getX());
    //     x = (c2 - c1) / (m1 - m2);
    //     y = m1*x + c1;
    //     return new Point(x,y);
    // }


    private double getIntercept(){
        return this.start.getY() - (this.getSlope()*this.start.getX());
    }

    public Point getIntersection(Line other){
        if(other == null || this.isParallel(other)){
            return null;
        }
        if (this.isVertical()) {
            double x = this.start.getX();
            double y = (other.getSlope()*x) + other.getIntercept();
            return new Point(x, y); 
        }
        if (other.isVertical()) {
            double x = other.start.getX();
            double y = (this.getSlope()*x) + this.getIntercept();
            return new Point(x,y);
        }
        double x = (other.getIntercept() - this.getIntercept()) / (this.getSlope() - other.getSlope());
        double y = (this.getSlope() * x) + this.getIntercept();
        return new Point(x,y);
    }

}