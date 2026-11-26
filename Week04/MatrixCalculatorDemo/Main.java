package Week04.MatrixCalculatorDemo;
// import java.util.Arrays;

public class Main{
    public static void main(String[] args) {
        double[][] a1 = {
            {1,2}, 
            {3,2}
        };
        double[][] a2 = {
            {0,4,7},
            {5,1,3}
        };
        double[][] a3 = {
            {1,2},
            {2,1}
        };
        // System.out.println(Arrays.toString(myGrid));
        Matrix m1 = new Matrix(a1);
        Matrix m2 = new Matrix(a2);
        Matrix m3 = new Matrix(a3);
        
        // Matrix m2 = new Matrix(2, 2);
        System.out.println(m2);
        m1.set(0, 1, 5);
        System.out.println(m1);
        System.out.println(m1.get(1, 0));
        System.out.println(m1.isSquare());
        System.out.println(m1.equals(m2));
        System.out.println(m1.add(m2));
        System.out.println(m1.subtract(m2));
        System.out.println(m1.scalar(5));

        System.out.println(m2.transpose());
        System.out.println(m1.trace());
        System.out.println(m2.trace());
        System.out.println(m1.multiply(m3));    
        System.out.println(m1.multiply(m2));    
        System.out.println(m3.determinant());   
        System.out.println(m2.determinant());   
    }
}