package OOPS.Abstraction.Interface;

import java.util.Scanner;

interface Calculator {
    void calculate(int a, int b);
}

interface AdvancedCalculator {
    void calculate(int a, int b, int c);
}

public class pract1 implements Calculator , AdvancedCalculator {


    Scanner sc = new Scanner(System.in);

    @Override
    public void calculate(int a, int b) {
        if (a>b){
            System.out.printf("A is greater"+a);
        }else {
            System.out.printf("B is greater"+b);
        }


    }

    @Override
    public void calculate(int a, int b, int c) {

        if (a < b && a<c){
            System.out.printf("A is smaller"+a);
        } else if (b<c && b<a) {
            System.out.printf("B is Smallerr"+b);

        }else {
            System.out.printf("C is smaller "+c);
        }

    }
}
