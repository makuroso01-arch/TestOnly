package test4_5_6if;

import java.util.Scanner;

public class Test4if_2 {
  public static void main(String[] args) {
    //키보드로 정수를 하나 입력받아, 입력받은 값이 짝수이면 ‘짝수입니다.’, 홀수이면 ‘홀수입
    //니다.’를 출력해보자.

    Scanner sc = new Scanner(System.in);
    System.out.print("정수 입력  : ");
    int num = sc.nextInt();

    if (num % 2 == 0 ){
      System.out.println("짝수입니다.");
    }
    else {
      System.out.println("홀수입니다.");

      System.out.println( num % 2 == 0 ? "짝수입니다." : "홀수입니다.");
    }
  }
}
