package Week06.ArrayDemo;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Array v1 = new Array();
        // System.out.println(v1);
        // v1.increment();
        // System.out.println(v1);
        Array v2 = (Array) v1.clone();
        Array v3 = v1.deepCopy();
        System.out.println("v1: " + v1);
        System.out.println("v2: " + v2);
        v2.increment();
        System.out.println("v2 after increment: " + v2);
        System.out.println("v1 after v2 increment: " + v1);
        System.out.println("v1: " + v1);
        System.out.println("v3: " + v3);
        v3.increment();
        System.out.println("v3 after increment: " + v3);
        System.out.println("v1 after v3 increment: " + v1);
    }
}