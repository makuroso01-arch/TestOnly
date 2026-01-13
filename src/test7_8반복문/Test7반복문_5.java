package test7_8반복문;

public class Test7반복문_5 {
  public static void main(String[] args) {
    //5 반복문을 사용하여 1 ~ 10까지의 합을 구하세요.

    int i = 1;
    int sum = 0;

    while (i < 11){
      sum = sum + i;
      i++;
    }

    System.out.println(sum);

    System.out.println();
    /// //////////////////////////
    int sum1 = 0;
    for (int j = 1 ; j < 11 ; j++){
      sum1 = sum1 + j;
    }
    System.out.println(sum1);
  }
}
