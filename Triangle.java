import java.util.Arrays;

public class Triangle {
    private Point p1;
    private Point p2;
    private Point p3;

    public Triangle() {
        this.p1 = new Point();
        this.p2 = new Point();
        this.p3 = new Point();
    }

    public Triangle(Point p1, Point p2, Point p3) {
        this.p1 = new Point(p1);
        this.p2 = new Point(p2);
        this.p3 = new Point(p3);
    }

    public Triangle(Triangle t) {
        this.p1 = new Point(t.p1);
        this.p2 = new Point(t.p2);
        this.p3 = new Point(t.p3);
    }

    public Point getP1() {
        return this.p1;
    }

    public Point getP2() {
        return this.p2;
    }

    public Point getP3() {
        return this.p3;
    }

    public double perimeter() {
        return this.p1.distance(this.p2) + this.p2.distance(this.p3) + this.p3.distance(this.p1);
    }

    public double area() {
        double a = this.p1.distance(this.p2);
        double b = this.p2.distance(this.p3);
        double c = this.p3.distance(this.p1);
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public boolean isRightAngle() {
        double[] sides = { this.p1.distance(this.p2), this.p2.distance(this.p3), this.p3.distance(this.p1) };
        Arrays.sort(sides);
        double a = sides[0];
        double b = sides[1];
        double c = sides[2];
        if (Math.pow(a, 2) + Math.pow(b, 2) == Math.pow(c, 2)) {
            return true;
        }
        return false;
    }

    public boolean isIsosceles() {
        if (this.p1.distance(this.p2) == this.p2.distance(this.p3)
                || this.p2.distance(this.p3) == this.p3.distance(this.p1)
                || this.p3.distance(this.p1) == this.p1.distance(this.p2)) {
            return true;
        }
        return false;
    }

    public boolean isEquilateral() {
        if (this.p1.distance(this.p2) == this.p2.distance(this.p3)
                && this.p2.distance(this.p3) == this.p3.distance(this.p1)) {
            return true;
        }
        return false;
    }

    public boolean isConcurrent(Triangle t) {
        double[] sides1 = { this.p1.distance(this.p2), this.p2.distance(this.p3), this.p3.distance(this.p1) };
        double[] sides2 = { t.p1.distance(t.p2), t.p2.distance(t.p3), t.p3.distance(t.p1) };
        Arrays.sort(sides1);
        Arrays.sort(sides2);
        if (sides1[0] == sides2[0] && sides1[1] == sides2[1] && sides1[2] == sides2[2]) {
            return true;
        }
        return false;
    }

    public void display() {
        System.out.println("Triangle: " + p1 + ", " + p2 + ", " + p3);
        System.out.println("Perimeter: " + perimeter());
        System.out.println("Area: " + area());
        System.out.println("Is Right Angle: " + isRightAngle());
        System.out.println("Is Isosceles: " + isIsosceles());
        System.out.println("Is Equilateral: " + isEquilateral());
    }

    public String toString() {
        return "Triangle: " + p1 + ", " + p2 + ", " + p3;
    }
}
