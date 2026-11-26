package Week02.GradeTrackerDemo;

import java.util.Scanner;

public class Student {
    private String name;
    private double test1;
    private double test2;

    public Student(String name){
        this.name = name;
    }

    public void printName(){
        System.out.println(this.name);
    }

    public void inputGrades(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter test 1 score: ");
        test1 = input.nextDouble();
        while(test1 < 0 || test1 > 100){
            System.out.print("Please enter a valid score: ");
            test1 = input.nextDouble();
        } 
        System.out.print("Enter test 2 score: ");
        test2 = input.nextDouble();
        while(test2 < 0 || test2 > 100){
            System.out.print("Please enter a valid score: ");
        test2 = input.nextDouble();
        } 
        // Must comment this input.close() when we have to use scanner more than 1 time.
        input.close();
    }

    public double getAverage(){
        return (test1 + test2) / 2;
    }

    public String getName(){
        return name;
    }

    @Override 
    public String toString(){
        return "Name: " + this.name + " - Test 1: " + this.test1 + " - Test 2: " + this.test2;
    }

}
