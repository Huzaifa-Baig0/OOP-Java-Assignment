package Week04.VectorDemo;

public class Main {
    public static void main(String[] args){
        Vector v1 = new Vector();
        Vector v2 = new Vector(4,5);
        Vector v3 = new Vector(v2);
        Vector v4 = new Vector(9,-3);
        Vector v5 = new Vector(5,-4);
        Vector v6 = new Vector(4,5);
        System.out.println(v2);
        System.out.println(v1);
        System.out.println(v2.getA());
        System.out.println(v4.getMagnitude());
        System.out.println(v2.dotProduct(v4));
        System.out.println(v2.crossProduct(v4));
        System.out.println(v2.dotProduct(v5));
        System.out.println(v2.isPerpendicular(v5));
        System.out.println(v2.isPerpendicular(v4));
        System.out.println(v2.isParallel(v6));
        System.out.println(v2.isParallel(v5));
        System.out.println(v2.angleBetween(v6));
        System.out.println(v2.angleBetween(v5));
        System.out.println(v2.angleBetween(v4));
        System.out.println(v5.unitVector());
        System.out.println(v2.projectionOn(v5));
        System.out.println(v2.projectionOn(v6));
        System.out.println(v2.equals(null));
        System.out.println(v2.equals(v3));
        System.out.println(v2.equals(v6));
        System.out.println(v2.equals(v5));

    }
}
