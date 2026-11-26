package Week01.CalculatorDemo;

public class Calculator {
    
    public double add(double first, double second){
        double sum = first + second;
        return sum;
    }

    public double subtract(double first, double second){
        double difference = first - second;
        return difference;
    }

    public double multiply(double first, double second){
        double product = first * second;
        return product;
    }

    public double divide(double first, double second){
        if(second == 0){
            System.out.println("Divisor must not be 0");
            return 0.0;
        }
        double quotient = first / second;
        return quotient; 
    }

    public double power(double base, int exponent){
        double result = 1;
        if(base == 0){
            System.out.println("Base cannot be zero");
            return 0.0;
        }
        else if(exponent == 0){
            return 1.0;
        }
        else if(exponent > 0){
            for(int i = 1; i <= exponent; i++){
                result *= base;
            }
            return result;
        }
        else{
            for(int i = -1; i >= exponent; i--){
                result *= 1 / base;
            }
            return result;
        }
    } 

    // public void power(double base, int exponent){
    //     double result = 1;
    //     if(exponent == 0){
    //         System.out.println(1.0);
    //     }
    //     if(exponent > 0){
    //         for(int i = 1; i <= exponent; i++){
    //             result *= base;
    //         }
    //         System.out.println(result);
    //     }
    //     if(exponent < 0){
    //         for(int i = -1; i >= exponent; i--){
    //             result *= 1 / base;
    //         }
    //         System.out.println(result);
    //     }
    // } 

    public double modulus(double first, double second){
        if(second == 0){
            System.out.println("Divisor must not be zero");
            return 0.0;
        }
        else {
            return first % second;
        }
    }

    public double average(double... number){
        double sum = 0;
        if(number.length == 0){
            System.out.println("Please enter some numbers to find average");
            return 0.0;
        }
        for(int i = 0; i < number.length; i++){
        sum += number[i];
        }       
        return sum / number.length;
    }

    public double maximum(double... number){
        if(number.length == 0){
            System.out.println("Please enter some number to find maximum");
            return 0.0;
        }
        double max = number[0];
        for(int i = 1; i < number.length; i++){
            if(number[i] > max){
                max = number[i];
            }
        }
            return max;
    }

    public double minimum(double... number){
        if(number.length == 0){
            System.out.println("Please enter some numbers to find minimum");
            return 0.0;
        }
        double min = number[0];
        for(int i = 1; i < number.length; i++){
            if(min > number[i]){
                min = number[i];
            }
        }
        return min;
    }
}
