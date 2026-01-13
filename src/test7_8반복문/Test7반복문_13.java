package test7_8반복문;

public class Test7반복문_13 {
  public static void main(String[] args) {
    //13 1부터 누적해서 합을 구하다 300이 최초로 넘었을 때 for문을 멈추고
    //그때까지의 합과 마지막으로 더해진 값을 각각 출력해라.

    int sum = 0;
    int i = 1;
    for(i = 1; sum <= 300; i++){
      sum = sum + i;
    }

    System.out.println(sum);
    System.out.println(i - 1); //마지막 더해진 값을 출력하고 난 후 i++을 한번 더 실행함을 주의하자.
  }
}
