package test7_8반복문;

public class Test8반복문_4 {
  public static void main(String[] args) {
    //4 숫자를 1부터 차례대로 더해가면서, 합이 50을 넘는 순간 반복을 중단하고 그때까지의 합과 마지막으로 더
    //한 숫자를 출력하세요. (break)

    int i = 1;
    int sum = 0;
    for (i = 1; sum <= 50; i++){
      sum = sum + i;
      }
    System.out.println("합 : " + sum);
    System.out.println("마지막 더한 수 : " + i);
    }
}
