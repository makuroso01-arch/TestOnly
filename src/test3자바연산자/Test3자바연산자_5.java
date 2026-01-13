package test3자바연산자;

public class Test3자바연산자_5 {
    public static void main(String[] args) {
        //다음 코드를 실행했을 때 출력 결과는 무엇인가.

        int a = 10;
        int b = 20;
        int z = (++a) + (b--);

        System.out.println("a = " + a + " b = " + b + " z = " + z);
        //a = 11, b = 19, z = 31
    }
}
