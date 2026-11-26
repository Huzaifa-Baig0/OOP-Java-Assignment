package Week02.TriangleDemo;

public class Main {
    public static void main(String[] args) {
        Triangle t1 = new Triangle();
        Triangle t2 = new Triangle(3);
        Triangle t3 = new Triangle(4,5);
        Triangle t4 = new Triangle(3,4,5);
        Triangle t5 = new Triangle(t3);
        System.out.println(Triangle.objectCount());
        System.out.println(t1.perimeter());
        System.out.println(t2.perimeter());
        System.out.println(t3.perimeter());
        System.out.println(t4.perimeter());
        System.out.println(t5.perimeter());
        System.out.println(t1);
        System.out.println(t4.isRightAngled());
    }
}
