package Week05.CircleWithPointDemo;
import Week02.PointDemo.*;

public class Main{
    public static void main(String[] args) throws CloneNotSupportedException{
        Circle c1 = new Circle();
        Circle c2 = new Circle(new Point(1,2), 2);
        // Circle c3 = new Circle(new Point(2,3), 0);
        Circle c4 = new Circle(new Point(2,3), 3);
        Circle c5 = new Circle(new Point(1,2), 2);
        System.out.println(c2);
        c2.set(new Point(2,3), 4);
        System.out.println(c2);
        System.out.println(c2.getRadius());
        System.out.println(c2.getCenter());
        System.out.println(c1);
        // System.out.println(c3);
        System.out.println(c2.getArea());
        System.out.println(c2.getCircumference());
        System.out.println(c2.contains(new Point(2, 3)));
        System.out.println(c2.contains(new Point(3, 3)));
        System.out.println(c2.distanceFrom(c4));
        System.out.println(c2.intersect(c4));
        System.out.println(c2.equals(c4));
        System.out.println(c2.equals(c5));
        Circle c6 = (Circle) c5.clone();
        System.out.println(c6);
        c6.moveCenter(4, 4);
        System.out.println(c5);
        System.out.println(c6);
        Circle c7 = c5.deepCopy();
        System.out.println(c7);
        c7.moveCenter(4, 4);
        System.out.println(c5);
        System.out.println(c7);

    }
}