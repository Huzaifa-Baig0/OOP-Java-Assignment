public class rationalNumbers {
    private int numerator;
    private int denominator;

    public rationalNumbers() {
        this.numerator = 0;
        this.denominator = 1;
    }

    public rationalNumbers(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public void setDenominator(int denominator) {
        this.denominator = denominator;
    }

    public rationalNumbers add(rationalNumbers number) {
        int newNumerator = this.numerator * number.denominator + number.numerator * this.denominator;
        int newDenominator = this.denominator * number.denominator;
        return new rationalNumbers(newNumerator, newDenominator);
    }

    public rationalNumbers subtract(rationalNumbers number) {
        int newNumerator = this.numerator * number.denominator - number.numerator * this.denominator;
        int newDenominator = this.denominator * number.denominator;
        return new rationalNumbers(newNumerator, newDenominator);
    }

    public rationalNumbers multiply(rationalNumbers number) {
        int newNumerator = this.numerator * number.numerator;
        int newDenominator = this.denominator * number.denominator;
        return new rationalNumbers(newNumerator, newDenominator);
    }

    public rationalNumbers divide(rationalNumbers number) {
        int newNumerator = this.numerator * number.denominator;
        int newDenominator = this.denominator * number.numerator;
        return new rationalNumbers(newNumerator, newDenominator);
    }

    public double toDecimal() {
        Double decimalValue = (double) numerator / denominator;
        return decimalValue;
    }

    public rationalNumbers reciprocate() {
        return new rationalNumbers(denominator, numerator);
    }

    public int gcd(int a, int b) {
        int temp = b;
        while (b != 0) {
            temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public int lcm(rationalNumbers number) {
        return (this.denominator * number.denominator) / gcd(this.denominator, number.denominator);
    }

    public String toString() {
        return numerator + "/" + denominator;
    }

}
