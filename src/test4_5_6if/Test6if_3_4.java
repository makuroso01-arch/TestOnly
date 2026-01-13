package test4_5_6if;

import java.util.Scanner;

public class Test6if_3_4 {
  public static void main(String[] args) {
    //3 간단한 계산기 프로그램 IF문을 활용하여 만들어 보자. 계산을 위해 두 정수가 필요하고,
    //연산자(+, -, *, /)를 입력받을 문자열 변수도 필요해 보인다. 만약 두 수를 각각 1, 2로 입력
    //받고 연산자로 +를 입력받았다면 출력결과는 ‘1 + 2 = 3’처럼 되어야한다. 그리고 연산자를
    //잘못 입력하였다면 ‘연산자를 잘못 입력하였습니다.’라고 출력되어야한다. 아래 결과예시처럼
    //프로그램이 될 수 있도록 코드를 작성하세요.(굵은 기울임체는 입력받는 부분이다.)
    //-결과예시 (1) -
    //첫 번째 수 : 3
    //두 번째 수 : 5
    //연산자 : *
    //3 * 5 = 15
    //-결과예시 (2) -
    //첫 번째 수 : 3
    //두 번째 수 : 5
    //연산자 : +
    //3 + 5 = 8
    //-결과예시 (3) -
    //첫 번째 수 : 3
    //두 번째 수 : 5
    //연산자 : A
    //연산자를 잘못 입력하였습니다.

    //키보드 입력을 위해 선언
    Scanner sc = new Scanner(System.in);
    //키보드로 입력받은 두 정수를 저장할 변수
    int num1, num2;
    //키보드로 입력받은 연산자를 저장할 변수
    String oper;
    //키보드로 두 정수 및 연산자를 입력
    System.out.print("첫 번째 수 : ");
    num1 = sc.nextInt();
    System.out.print("두 번째 수 : ");
    num2 = sc.nextInt();
    System.out.print("연산자 : ");
    oper = sc.next();

    //연산자에 따라 조건 구분
    if (oper.equals("+")){
      System.out.println( num1 + " + " + num2 + " = " + (num1 + num2));
    }
    else if(oper.equals("-")){
      System.out.println( num1 + " - " + num2 + " = " + (num1 - num2));
    }
    else if(oper.equals("*")){
      System.out.println( num1 + " * " + num2 + " = " + (num1 * num2));
    }
    else if(oper.equals("/")){
      System.out.println( num1 + " / " + num2 + " = " + (num1 / (double)num2));
    }
    else {
      System.out.println("연산자를 잘못입력했습니다.");
    }

    //4 위의 문제를 switch문을 사용하여 풀어보세요.
    switch (oper){
      case "+":
        System.out.println( num1 + " + " + num2 + " = " + (num1 + num2));
        break;

      case "-":
        System.out.println( num1 + " - " + num2 + " = " + (num1 - num2));
        break;

      case "*":
        System.out.println( num1 + " * " + num2 + " = " + (num1 * num2));
        break;

      case "/":
        System.out.println( num1 + " / " + num2 + " = " + (num1 / (double)num2));

      default:
        System.out.println("연산자를 잘못입력했습니다.");
    }

  }
}
