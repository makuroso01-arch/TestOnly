package test7_8반복문;

public class Test7반복문_10 {
  public static void main(String[] args) {
    //10 다음 프로그램의 실행 결과를 예측해보세요.

    int i = 0, k = 0;
    for (i = 1; i < 100; i++){
      k += i; // k = k + i;
      if (k > 100)
        break;
    }
    System.out.println(i);
  }
}
//14(k)(1 3 6 10 15 21 28 36 45 55 66 78 91 105)
//i     1 2 3  4  5  6  7  8  9 10 11 12 13 14
