public class Main {
    public static void main(String[] args) {

        Point p1 = new Point(1.2, 2.4);
        Point p2 = new Point(3.0, 4.0);
        Point p3 = new Point(5, 0);
        Point p4 = new Point(p1);
        p1.display();
        p2.display();
        p3.display();
        p4.display();

        Point sum = p1.add(p2);
        Point diff = p1.subtract(p2);
        System.out.println("sum = " + sum);
        System.out.println("diff = " + diff);

        System.out.println("p1 x = " + p1.getX() + ", p1 y = " +
                p1.getY());
        System.out.println("p1.distance(p2) = " + p1.distance(p2));
        System.out.println(Point.distance(p1, p2));

        Triangle t1 = new Triangle();
        Triangle t2 = new Triangle(p1, p2, p3);
        Triangle t3 = new Triangle(new Point(0, 0), new Point(3, 0), new Point(0, 4));
        Triangle t4 = new Triangle(t2);

        System.out.println("t1 = " + t1);

        System.out.println("t1 = " + t1);
        System.out.println("t2 P1 = " + t2.getP1());
        System.out.println("t2 P2 = " + t2.getP2());
        System.out.println("t2 P3 = " + t2.getP3());

        System.out.println("Perimeter of t2 = " + t2.perimeter());
        System.out.println("Area of t2 = " + t2.area());
        System.out.println("Is t3 Right Angle: " + t3.isRightAngle());
        System.out.println("Is t2 Isosceles: " + t2.isIsosceles());
        System.out.println("Is t2 Equilateral: " + t2.isEquilateral());

        System.out.println("Is t2 Concurrent with t4: " + t2.isConcurrent(t4));
    }
}
