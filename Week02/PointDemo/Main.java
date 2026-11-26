package Week02.PointDemo;

public class Main {
    public static void main(String[] args) {
    Point p1 = new Point();
    Point p2 = new Point(5, 6);
    Point p3 = new Point(p2);
    Point p4 = new Point(5, 7);
    System.out.println(p1);
    System.out.println(p2);
    System.out.println(p3);
    p3.set(3, 7);
    System.out.println(p3);
    System.out.println(p2.add(p3));
    System.out.println(p3.subtract(p2));
    System.out.println(p2.distanceTo(p3));
    System.out.println(p2.distanceFromOrigin());
    System.out.println(p2.getX());
    System.out.println(p2.getY());
    System.out.println(p2.equals(p4));
    System.out.println(p2.equals(p3));

    }
    
}
