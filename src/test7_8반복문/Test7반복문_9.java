package test7_8반복문;

public class Test7반복문_9 {
  public static void main(String[] args) {
    //9 다음 프로그램의 실행 결과를 예측해보세요.

    int i = 0;
    while (i < 100){
      i = i + 2;
    }
    System.out.println(i);
  }
}
// 100 (2 4 6 8 10 ....96 98 100 -> 100은 조건에 부합하지 않으므로 마지막 100에서 멈춤.
// 결국 i는 100에서 멈추고 i를 출력하면 100이 됨)
