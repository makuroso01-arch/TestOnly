package test12_13_14메서드;

public class TestT {
    public static void main(String[] args) {

        //1
//        num1(5);

        //2
//        num2(6);

        //3
        int rswult = num3();
        System.out.println("랜덤 숫자: " + rswult);
    }

    //1 정수 하나를 매개변수로 받아 해당 정수의 구구단을 출력하는 메소드를 만들고 호출해보세요.
    public static void num1(int a){
        for (int i=1;i<10;i++){
            System.out.println(a + " * " + i + " = " + a*i);
        }
    }

    //2 정수 하나를 매개변수로 받아, 1 ~ 100까지의 수 중에서 매개변수로 받은 수의 배수를 출력하는 메소드를 만들고 호출해보세요.
    public static void num2(int b){
        for (int i=b;i<=100;i+=b){
            System.out.println(i + " ");
        }
    }

    //3 Math.random() 메소드를 활용하여 1~ 50의 수 중 랜덤한 정수를 리턴하는 메소드를 만들고 호출해보자.
    public static int num3(){
        int randomNum = (int) (Math.random()*50)+1;
        return randomNum;
    }

}


