package Matrix1D_Demo;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        int[] source = {1, 2, 3, 4, 5, 6};
        Matrix original = new Matrix(2, 3, source);
        Matrix shallow = original.clone();
        Matrix deep = original.deepCopy();
        System.out.println(Arrays.toString(source));
        System.out.println(original);
        System.out.println(original.get(1, 2));
        original.set(1, 2, 8);
        System.out.println(original);
        System.out.println(original.get(1, 2));

        shallow.set(0, 1, 99);
        System.out.println("Original after shallow" + original);

        deep.set(1, 2, 88);
        System.out.println("Original after deep: " + "\n" + original);
        System.out.println("Deep: " + "\n" +  deep);

    }
}
