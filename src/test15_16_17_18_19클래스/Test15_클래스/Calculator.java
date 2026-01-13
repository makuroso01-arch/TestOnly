package test15_16_17_18_19클래스.Test15_클래스;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("첫번째 정수: ");
        int num1 = sc.nextInt();
        System.out.print("두번째 정수: ");
        int num2 = sc.nextInt();
        System.out.print("연산자: ");
        String a = sc.next();

        System.out.println(num1 + " " + a + " " + num2 + " = " + (num1 + num2));




    }
}
