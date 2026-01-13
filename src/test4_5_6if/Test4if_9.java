package test4_5_6if;

import java.util.Scanner;

public class Test4if_9 {
  public static void main(String[] args) {
    //정수형 변수를 두 개 선언하고, scanner로 값을 입력받는다. 입력받은 수의 크기를 비교하
    //여 큰수부터 나열하여 출력하여라.(굵은 기울기체는 사용자가 입력하는 부분이다)
    //-출력예시-
    //첫번째 수 : 10
    //두번째 수 : 20
    //20 > 10

    Scanner sc = new Scanner(System.in);
    int a, b;
    System.out.print("첫번째 수 : ");
    a = sc.nextInt();
    System.out.print("두번째 수 : ");
    b = sc.nextInt();


    if (a > b) {
      System.out.println(a + " > " + b);
    }
    else {
      System.out.println(b + " > " + a);
    }

//    int max; // 두 수 중 큰 수를 저장
//    int min; // 두 수 중 작은 수를 저장
//
//    if (a > b){
//      max = a;
//      min = b;
//    }
//    else {
//      max = b;
//      min = a;
//    }

    int max = a > b ? a : b; // 두 수 중 큰 수를 저장
    int min = a > b ? b : a;
    System.out.println(max + " > " + min);



  }
}
