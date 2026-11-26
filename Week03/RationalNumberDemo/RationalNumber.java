package Week03.RationalNumberDemo;

public class RationalNumber {
    private int numerator;
    private int denominator;

    public RationalNumber(){
        this.numerator = 0;
        this.denominator = 1;
    }

    public RationalNumber(int numerator, int denominator){
        if(denominator == 0){
            System.out.println("Denominator must not be 0. Setting denominator to 1!");
            this.numerator = numerator;
            this.denominator = 1;
        }
        else if(denominator < 0){
            this.numerator = -numerator;
            this.denominator = -denominator;
        }
        else{
            this.numerator = numerator;
            this.denominator = denominator;
        }
    }

    public RationalNumber(RationalNumber other){
        this.numerator = other.numerator;
        this.denominator = other.denominator;
    }

    public int getNumerator(){
        return this.numerator;
    }

    public int getDenominator(){
        return this.denominator;
    }

    @Override
    public String toString(){
        if(this.denominator == 1){
            return "Rational Number is: " + this.numerator;
        }
            return "Rational Number is: " + this.numerator + "/" + this.denominator;
    }

    public RationalNumber reciprocal(){
        return new RationalNumber(this.denominator, this.numerator);
    }

    public RationalNumber add(RationalNumber other){
        int a = (this.numerator*other.denominator) + (this.denominator*other.numerator);
        int b = this.denominator*other.denominator;
        return new RationalNumber(a, b);
    }

    public RationalNumber subtract(RationalNumber other){
        int a = (this.numerator*other.denominator) - (this.denominator*other.numerator);
        int b = this.denominator*other.denominator;
        return new RationalNumber(a, b);
    }

    public RationalNumber multiply(RationalNumber other){
        return new RationalNumber(this.numerator*other.numerator, this.denominator*other.denominator);
    }

    public RationalNumber divide(RationalNumber other){
        return new RationalNumber(this.multiply(other.reciprocal()));
    }

    public boolean equals(RationalNumber other){
        return other != null && this.numerator*other.denominator == other.numerator*this.denominator;
    }

    public static int gcd(int a, int b){
        System.out.println("gcd(" + a + "," + b + ")");
        if(b != 0){
            return gcd(b, a % b);
        }
            return a;
    }

    public static int gcd2(int a, int b){
        while(b != 0){
            System.out.println("gcd(" + a + "," + b + ")");
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }

    public RationalNumber simplify(){
        int t = gcd(numerator, denominator);
        return new RationalNumber(this.numerator / t, this.denominator / t);
    }

}
