package Week03.ComplexNumberDemo;

public class ComplexNumber {
    private double real;
    private double imaginary;

    public ComplexNumber(){
        this.real = 0;
        this.imaginary = 0;
    }

    public ComplexNumber(double real, double imaginary){
        this.real = real;
        this.imaginary = imaginary;
    }

    public ComplexNumber(ComplexNumber other){
        this.real = other.real;
        this.imaginary = other.imaginary;
    }

    public double getReal(){
        return this.real;
    }

    public double getImaginary(){
        return this.imaginary;
    }

    @Override 
    public String toString(){
        if(this.imaginary >= 0){
        return  this.real + " + " + this.imaginary + "i";
        }
        else{
        return  this.real + " - " + (-this.imaginary) + "i";
        }
    }

    public ComplexNumber add(ComplexNumber other){
        return new ComplexNumber((this.real + other.real),(this.imaginary + other.imaginary));
    }

    public ComplexNumber subtract(ComplexNumber other){
        return new ComplexNumber(this.real - other.real, this.imaginary - other.imaginary);
    }

    public ComplexNumber conjugate(){
        return new ComplexNumber(this.real, - this.imaginary);
    }

    public ComplexNumber multiply(ComplexNumber other){
        return new ComplexNumber((this.real*other.real - this.imaginary*other.imaginary), (this.real*other.imaginary + this.imaginary*other.real));
    }

    public ComplexNumber additiveInverse(){
        return new ComplexNumber(- this.real, - this.imaginary);
    }

    public ComplexNumber multiplicativeInverse(){
        double denominator = (this.real*this.real) + (this.imaginary*this.imaginary);
        if(denominator == 0){
            System.out.println("Multiplicative inverse doesn't exists!");
            return new ComplexNumber(0, 0);
        }
        else{
        return new ComplexNumber(this.real / denominator, - this.imaginary / denominator);
        }
    }

}
