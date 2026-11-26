package Week03.ComplexNumberDemo;

public class Main {
    public static void main(String[] args) {
    ComplexNumber c1 = new ComplexNumber(3,4);
    ComplexNumber c2 = new ComplexNumber(1,-7);
    ComplexNumber c3 = new ComplexNumber(0, 0);

    System.out.println(c1.add(c2));
    System.out.println(c1.subtract(c2));
    System.out.println(c1.conjugate());
    System.out.println(c2.conjugate()); 
    System.out.println(c1.multiply(c2));
    System.out.println(c1.additiveInverse());
    System.out.println(c2.additiveInverse());
    System.out.println(c1.multiplicativeInverse());
    System.out.println(c3.multiplicativeInverse());
    }
} 
