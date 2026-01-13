package test7_8반복문;

public class Test7반복문_4 {
  public static void main(String[] args) {
    //4 출력문을 한번만 사용하여 10 ~ 0 까지 출력해 보세요.

    //10~0까지 출력
    int i = 10;

    while (i > -1){
      System.out.println(i);
      i--;
    }


    System.out.println();
    /// ////////////////////
    for (int j = 10; j > -1; j--){
      System.out.println(j);
    }
  }
}
