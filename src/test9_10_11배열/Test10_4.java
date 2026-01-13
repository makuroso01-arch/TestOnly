package test9_10_11배열;

public class Test10_4 {
  public static void main(String[] args) {
    //Math.random(); 이라는 메소드가 있다. 이 메소드는 0 ~ 1까지 사이의 실수 중 랜덤한 수를 전달해준다.
    //예를 들어 double d = Math.random();을 하면 0.0 <= d < 1 중 임의의 실수 값이 d에 할당된다.
    //이를 활용하여 정수형 변수 I에 50 <= I < 100 의 임의의 정수를 저장해보라.(배열문제아님)

//    double d = Math.random(); //0.0 <= d < 1
//    System.out.println(d);
//
//    int[] I = new int[6];
//    int re = (int) (Math.random() * 49 +1);

    //*원리 파악(3단계 공식 필요.): Math.random()의 기본 범위는 0.0 <= d < 1.0
    //                          원하는 50 <= I < 100을 만들려면 세 단계를 거쳐야 함.
    //1단계: 곱하기(범위 늘리기) -> 구하려는 정수의 개수가 몇 개인지 먼저 계산.
    //      100 - 50 = 50개. Math.random() * 50을 하면 범위가 0.0 <= d < 50.0으로 늘어남.
    //2단계: 형변환(소수점 버리기): 정수로 만들어야 하니 (int)를 붙여 소수점 제거.
    //      (int)(Math.random() * 50)을 하면 범위가 0 <= I < 50인 정수가 됨. (0부터 49까지)
    //3단계: 더하기(시작점 옮기기): 시작점을 0이 아니라 50으로 해야함.
    //      범위가 50 <= I < 100으로 이동.

    double d = Math.random(); // 0.0 <= d < 1.0
    int I = (int)(d * 50) + 50;

    System.out.println(I);

    //공식처럼 외우는 팁: *주의 Math.random()는 반드시 전체를 괄호로 감싸준 뒤 형변환을 해야함. 0되면 안되잖아!!
    //(int)(Math.random() * 개수) + 시작값
    //개수: (끝값 - 시작값) -> 100 - 50 = 50
    //시작값: 50


  }
}
