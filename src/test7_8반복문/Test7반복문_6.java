package test7_8반복문;

public class Test7반복문_6 {
  public static void main(String[] args) {
    //6 1 ~ 100까지 숫자 중 3의 배수인 수의 개수를 구하세요.

    //1~100까지 숫자 중 3의 배수인 수의 개수
    int cnt = 0; //3의 배수의 갯수를 저장할 변수
    int i = 1;

    //1. 1~100까지 반복하면서 해당 숫자가 3의 배수인지 체크
    //2. 3의 배수라면 cnt 값을 1 증가시킨다.
    //3. cnt를 출력

    while (i < 101){
      if (i % 3 == 0){
        cnt++;
      }
      i++;
    }
    System.out.println(cnt);

    System.out.println();
    /// ///////////////////////////////////
    int cnt1 = 0;
    for (int j = 1 ; j < 101 ; j++){
      if (j % 3 == 0){
       cnt1++;
      }
    }
    System.out.println(cnt1);
  }
}
