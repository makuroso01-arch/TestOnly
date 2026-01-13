package test7_8반복문;

public class Test7반복문_12 {
  public static void main(String[] args) {
    //12 구구단 2단을 아래와 같은 형태가 나오도록 반복문을 이용하여 출력하여라.
    //-예시-
    //2 * 1 = 2
    //2 * 2 = 4
    //2 *3 = 6
    //...
    //2 * 9 = 18

    int i = 1;

    while (i < 10){
      System.out.println("2 * " + i + " = " + 2*i);
      i++;
    }

    System.out.println();
    /// /////////////////////////////////
    for (int j = 1; j < 10; j++){
      System.out.println("2 * " + j + " = " + 2*j);
    }

  }
}
