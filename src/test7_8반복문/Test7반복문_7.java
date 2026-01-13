package test7_8반복문;

public class Test7반복문_7 {
  public static void main(String[] args) {
    //7 1 ~ 100까지의 숫자 중 5의 배수인 수를 모두 출력하고, 5의 배수인 수의 개수도 출력해
    //보세요.

    int i = 1;
    int cnt = 0;

    //1~100까지의 숫자 중 5의 배수인 수를 모두 출력
    //5의 배수인 수의 개수
    while (i < 101){
      if (i % 5 == 0) {
        System.out.print(i + " "); //5의 배수 모두 출력 및 수 간격 띄우기
        cnt++; //5의 배수 개수 1씩 증가
      }
      i++;
    }
    System.out.println(); // 개행
    System.out.println(cnt); // 개수 출력


    System.out.println();
    /// /////////////////////////////////
    int cnt1 = 0;
    for (int j = 1 ; j < 101 ; j++){
      if (j % 5 == 0){
        System.out.print(j + " ");
        cnt1++;
      }
    }

    System.out.println();
    System.out.println(cnt1);
  }
}
