package test7_8반복문;

public class Test8반복문_1 {
  public static void main(String[] args) {
    //1~10까지의 숫자 중에서 홀수만 출력하는 프로그램을 작성(continue 사용)
    //코드는 main 메서드의 첫 줄부터 차례로 실행한다.
    for (int i = 1; i < 11; i++){
      if (i % 2 == 0){
        continue;
      }

      System.out.println(i);
    }



  }
}
