package test4_5_6if;

import java.util.Scanner;

public class Test4if_3 {
  public static void main(String[] args) {
    //a, b 두 변수 선언 후 키보드로 입력받은 정수를 각각 저장한다. 그 후 a의 값이 크다면
    //‘a가 큽니다.’를, b의 값이 크면 ‘b가 큽니다’를, 두 변수의 값이 같다면 ‘같습니다.’를 출력해
    //보자.

    Scanner sc = new Scanner(System.in);
    int a, b;
    System.out.print("첫번째 수 : ");
    a = sc.nextInt();
    System.out.print("두번째 수 : ");
    b = sc.nextInt();

    if(a > b){
      System.out.println("a가 큽니다.");
      }

    else if(a < b){
      System.out.println("b가 큽니다.");
      }
    else{
      System.out.println("같습니다.");
      }

      System.out.println( a > b ? "a가 큽니다." : b > a ? "b가 큽니다." : "같습니다." );
    }
  }

