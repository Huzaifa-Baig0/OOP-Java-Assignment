package Week03.TriangleWithPointDemo;
import Week02.PointDemo.*;

public class Main {
    public static void main(String[] args) {
        TriangleWithPoint t1 = new TriangleWithPoint(new Point(3,3), new Point(9,8), new Point(1,1));
        TriangleWithPoint t2 = new TriangleWithPoint(t1);
        TriangleWithPoint t3 = new TriangleWithPoint(new Point(9.2,6.7), new Point(11,2), new Point(9,4));
        // System.out.println(t1);
        // System.out.println(t2);
        // System.out.println(t2.getPointA());
        // System.out.println(t2.getPointB());
        // System.out.println(t2.getPointC());


        System.out.println(TriangleWithPoint.isValid(new Point(0,0), new Point(1,1), new Point(2,2)));
        System.out.println(TriangleWithPoint.isValid(new Point(3,3), new Point(9,8), new Point(1,1)));
        System.out.println(t2.getCentroid());
        System.out.println(t1.perimeter());
        System.out.println(t1.area());
        System.out.println(t3.area());
    }
}
