package Interfaces;

import java.util.Scanner;

interface Client {
    void input();
    void output();
}

interface Client2 {
    int add(int first, int second);
    int subtract(int first, int second);
}

class Huzaifa implements Client, Client2{
    private String name;
    private int salary;

    public void input(){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter username: ");
        name = s.nextLine();
        System.out.print("Enter Salary: ");
        salary = s.nextInt();
        s.close();
    }

    public void output(){
        System.out.println("Name: " + this.name + "\n" + "Salary: " + this.salary);
    }

    public int add(int first, int second){
        return first + second;
    }

    public int subtract(int first, int second){
        return first - second;
    }

    public static void main(String[] args) {
        Client bhai = new Huzaifa();
        bhai.input();
        bhai.output();

        Client2 baji = new Huzaifa();
        System.out.println(baji.add(2, 3));
        System.out.println(baji.subtract(3, 2));
    }
}
