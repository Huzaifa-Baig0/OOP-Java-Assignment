public class complexNumbers {
    private double real;
    private double imaginary;

    public complexNumbers() {
        this.real = 0.0;
        this.imaginary = 0.0;
    }

    public complexNumbers(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public double getReal() {
        return real;
    }

    public double getImaginary() {
        return imaginary;
    }

    public void setReal(double real) {
        this.real = real;
    }

    public void setImaginary(double imaginary) {
        this.imaginary = imaginary;
    }

    public complexNumbers add(complexNumbers number) {
        double newReal = this.real + number.real;
        double newImaginary = this.imaginary + number.imaginary;
        return new complexNumbers(newReal, newImaginary);
    }

    public complexNumbers subtract(complexNumbers number) {
        double newReal = this.real - number.real;
        double newImaginary = this.imaginary - number.imaginary;
        return new complexNumbers(newReal, newImaginary);
    }

    public complexNumbers multiply(complexNumbers number) {
        double newReal = this.real * number.real - this.imaginary * number.imaginary;
        double newImaginary = this.real * number.imaginary + this.imaginary * number.real;
        return new complexNumbers(newReal, newImaginary);
    }

    public complexNumbers divide(complexNumbers number) {
        double denominator = number.real * number.real + number.imaginary * number.imaginary;
        double newReal = (this.real * number.real + this.imaginary * number.imaginary) / denominator;
        double newImaginary = (this.imaginary * number.real - this.real * number.imaginary) / denominator;
        return new complexNumbers(newReal, newImaginary);

    }

    public double modulus() {
        return Math.sqrt(real * real + imaginary * imaginary);
    }

    public complexNumbers conjugate() {
        return new complexNumbers(real, -imaginary);
    }

    public boolean equals(complexNumbers number) {
        return this.real == number.real && this.imaginary == number.imaginary;
    }

    public String toString() {
        if (imaginary >= 0) {
            return real + " + " + imaginary + "i";
        } else {
            return real + " - " + (-imaginary) + "i";
        }
    }

}