package Week03.RationalNumberDemo;

public class Main {
    public static void main(String[] args) {
        RationalNumber r1 = new RationalNumber();
        RationalNumber r2 = new RationalNumber(2,5);
        RationalNumber r3 = new RationalNumber(r2);
        RationalNumber r4 = new RationalNumber(3,4);
        RationalNumber r5 = new RationalNumber(3,4);
        RationalNumber r6 = new RationalNumber(3,9);
        System.out.println(r2.getNumerator());
        System.out.println(r2.getDenominator());
        System.out.println(r3);
        System.out.println(r1);
        System.out.println(r2.reciprocal());
        System.out.println(r2.add(r4));
        System.out.println(r4.subtract(r2));
        System.out.println(r2.multiply(r4));
        System.out.println(r2.divide(r4));
        System.out.println(r4.equals(r5));
        System.out.println(r4.equals(null));
        System.out.println("GCD = " + RationalNumber.gcd(48, 18));
        System.out.println("GCD = " + RationalNumber.gcd2(48, 18));
        System.out.println(r6.simplify());
        System.out.println(r5.add(r4).simplify());
    }
}
