package test4_5_6if;

import java.util.Scanner;

public class Test5if_2 {
  public static void main(String[] args) {
    //2차원 평면에서 하나의 직사각형은 두 점으로 표현된다. (50, 50)과 (100, 100)의 두 점으로 이루어진 사각형이 있다고 하자.
    // 이 때 키보드로부터 한 점을 구성하는 정수 x와 y 값을 입력받고 점(x, y)가 이 직사각형 안에 있는지를 판별하는 프로그램을 작성해.

    Scanner sc = new Scanner(System.in);
    System.out.print("점 (x, y)의 자료를 입력하시오 >>");
    int xPos = sc.nextInt();
    int yPos = sc.nextInt();

    //입력한 점이 사각형 안에 있다면
    if (xPos >= 50 && xPos <= 100 && yPos >= 50 && yPos <= 100) {
      System.out.println("사각형 안에 있습니다.");
    } else {
      System.out.println("사각형 안에 없습니다.");
    }
  }
}
