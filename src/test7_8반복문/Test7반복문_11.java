package test7_8반복문;

import java.util.Scanner;

public class Test7반복문_11 {
  public static void main(String[] args) {
    //11 키보드로 두 정수를 입력받아 입력받은 두 정수 사이의 모든 정수의 합을 출력
    //단, 두 정수 사이의 모든 정수는 입력하는 정수를 포함한다.

    Scanner sc = new Scanner(System.in);

    System.out.print("정수1 입력 : ");
    int i = sc.nextInt(); // 시작 정수
    System.out.print("정수2 입력 : ");
    int j = sc.nextInt(); // 마지막 정수
    int sum = 0;

    while (i < j + 1){
      sum = sum + i;
      i++;
    }
    System.out.println(sum);

    System.out.println();
    /// ///////////////////////////
    System.out.print("정수1 입력 : ");
    int o = sc.nextInt(); // 시작 정수
    System.out.print("정수2 입력 : ");
    int u = sc.nextInt(); // 마지막 정수
    int sum1 = 0; // 합의 정수

    //for문에서는 키보드로 입력받을 시작 정수값을 받을 정수를 생성해야 함을 주의하자.
    for (int p = o; p < u + 1; p++){
      sum1 = sum1 + p;
    }
    System.out.println(sum1);

  }
}
