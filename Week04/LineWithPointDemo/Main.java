package Week04.LineWithPointDemo;
import Week02.PointDemo.*;

public class Main{
    public static void main(String[] args) {
        Line l1 = new Line();
        Line l2 = new Line(new Point(2,3), new Point(4,5));
        Line l3 = new Line(l2);
        Line l4 = new Line(new Point(2,3), new Point(2,5));
        Line l5 = new Line(new Point(6,7), new Point(1,7));
        Line l6 = new Line(new Point(2,3), new Point(4,5));
        Line l7 = new Line(l4);
        Line l8 = new Line(new Point(4,5), new Point(2,3));
        Line l9 = new Line(new Point(0,-3), new Point(2,1));
        Line l10 = new Line(new Point(0,0), new Point(2,4));
        Line l11 = new Line(new Point(14,20), new Point(21,44));
        System.out.println(l1);
        System.out.println(l2);
        System.out.println(l3);
        System.out.println(l3.getStart());
        System.out.println(l3.getEnd());
        System.out.println(l2.getLength());
        System.out.println(l2.isVertical());
        System.out.println(l4.isVertical());
        System.out.println(l2.isHorizontal());
        System.out.println(l5.isHorizontal());
        System.out.println(l2.getSlope());
        System.out.println(l4.getSlope());
        System.out.println(l5.getSlope());
        System.out.println(l2.isParallel(l3));
        System.out.println(l2.isParallel(null));
        System.out.println(l4.isParallel(l7));
        System.out.println(l4.isParallel(l6));
        System.out.println(l2.equals(l6));
        System.out.println(l2.equals(null));
        System.out.println(l2.equals(l4));
        System.out.println(l2.equals(l8));
        System.out.println(l2.getEquation());
        System.out.println(l4.getEquation());
        System.out.println(l9.getEquation());
        System.out.println(l10.getEquation());
        System.out.println(l2.getIntersection(l10));
        System.out.println(l2.getIntersection(null));
        System.out.println(l2.getIntersection(l8));
        System.out.println(l4.getIntersection(l6));
        System.out.println(l6.getIntersection(l4));
        System.out.println(l11.getIntersection(l10));
    }
}