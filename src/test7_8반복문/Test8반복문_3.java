package test7_8반복문;

public class Test8반복문_3 {
  public static void main(String[] args) {
    //3 1~20까지의 숫자 중에서 3의 배수가 아닌 수들의 합을 구하는 프로그램을 작성
    int sum = 0;
    for (int i = 1; i < 21; i++){
      if (i % 3 == 0){
        continue;
      }
      sum = sum +i;
    }
    System.out.println(sum);

//      int sum = 0;
//      int i = 1;
//    while (i < 21){
//      sum = sum + i;
//      if (sum % 3 == 0){
//        continue;
//      }
//      i++;
//    }
//    System.out.println(sum);
  }
}
