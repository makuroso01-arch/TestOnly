package test7_8반복문;

import java.util.Scanner;

public class Test7반복문_8 {
  public static void main(String[] args) {
    //8 키보드로 정수를 입력받아 1부터 입력받은 수까지 중 짝수의 개수를 구하세요.

    Scanner sc = new Scanner(System.in);

    System.out.print("정수 입력 : ");
    int i = sc.nextInt();
    int j = 1;
    int cnt = 0;


    while (j < i + 1){
        if (j % 2 == 0){
          cnt++;
      }
      j++;
    }
    System.out.println(cnt);


    System.out.println();
    /// ////////////////////////
    System.out.print("정수 입력 : ");
    int o = sc.nextInt();
    int cnt1 = 0;

    for (int u = 1 ; u < o + 1 ; u++){
      if (u % 2 == 0){
        cnt1++;
      }
    }
    System.out.println(cnt1);
  }
}
