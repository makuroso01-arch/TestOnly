package test12_13_14메서드;

import java.util.Scanner;

public class Test13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //1
//        int result = num(5, 4);
//        System.out.println("결과값: " + result);

        //2
//        System.out.print("첫번째 정수: ");
//        int b = sc.nextInt();
//        System.out.print("두번째 정수: ");
//        int b1 = sc.nextInt();
//        int result = num1(b, b1);
//        System.out.println(result);

        //3
//        int result = num2(4,5);
//        System.out.println("큰 숫자: " + result);
//
        //4
//        String result = word("미나는", " 똑똑하다.");
//        System.out.println(result);

        //5
//        System.out.println(num3(60));

        //6
//        System.out.println(num4(5));

        //7
//        System.out.println(num5(3.0));

        //8
//        System.out.println(num6(5, 7, 9));

        //9
//        System.out.println(num7(5));

        //10
        System.out.println(word1("미나"));


    }

    //1 두 정수를 매개변수로 받아, 두 정수의 합을 리턴하는 메소드를 선언하고 호출하여 결과를 확인하세요.
    public static int num(int a, int a1){
        System.out.println("첫번째 정수: " + a);
        System.out.println("두번째 정수: " + a1);

        int sum = a + a1;
        return sum;
    }

    //2 scanner로 입력받은 두 정수를 매개변수로 받아, 두 정수의 곱을 리턴하는 메소드를 선언하고 호출하여 결과를 호학인해보세요.
    public static int num1(int b, int b1){

        int mul = b * b1;
        return mul;

    }

    //3 두 정수를 매개변수로 받아, 두 정수 중 큰 숫자를 리턴하는 메소드를 선언하고 사용해보세요.
    public static int num2(int c, int c1){

            if (c > c1) return c;
            else if (c1 > c) return c1;
            else {
                System.out.println("두 수가 같습니다.");
                return c1;
            }

    }

    //4 두 문자열을 매개변수로 받아, 두 문자열의 나열결과를 리턴하는 메소드를 선언하고 사용해보세요.
    public static String word(String a, String a1){

        String a2 = a + a1;
        return a2;
    }

    //5 임의의 정수를 매개변수로 받아, 만약 매개변수로 받은 정수가 90 이상이면 ‘A’, 70 이상이면
    //‘B’, 그 외의 수가 들어오면 ‘C’를 리턴하는 메소드를 선언하고 사용해보세요.
    public static String num3(int d){

        if (d>=90) return "A";
        else if (d>=70) return "B";
        else return "C";

    }

    //6 매개변수로 정수를 입력받아, 입력받은 정수를 문자열로 리턴하는 메소드를 선언하고 사용해보세요.
    public static String num4(int e){

        String e1;
        e1= "" + e;
        return e1;

        //return String.valueOf(e); -? String.valueOf() 숫자를 문자로 바꾸는 코드. 알아두면 유용함.

    }

    //7 실수를 매개변수로 받아, 그 수의 제곱 값을 리턴하는 메소드를 만들고 사용해보세요.
    public static double num5(double a){

        double a1 = a * a;
        return a1;

        //기능                    코드                     예시 (a=9)
        //제곱 (곱하기)           a * a                    9 * 9 = 81
        //제곱 (지수)          Math.pow(a, n)             Math.pow(9, 2) = 81
        //제곱근 (뿌리, 루트)   Math.sqrt(a)                (루트)9 = 3.0

        //Math(수학)야, a를 2제곱(power) 해줘! 라는 뜻이에요.
        //Math.pow(a, 2): $a^2$ (제곱)
        //Math.pow(a, 3): $a^3$ (세제곱)
        //return Math.pow(a, 2);
    }

    //8 세 정수를 매개변수로 받아, 세 정수의 평균을 리턴하는 메소드를 선언하고 사용해보세요.
    public static double num6(int f, int f1, int f2){
        System.out.println("첫 번째 정수: " + f);
        System.out.println("두 번째 정수: " + f1);
        System.out.println("세 번째 정수: " + f2);

        int sum = f + f1 + f2;

        double avg = (double) sum/3.0;
        return avg;

    }

    //9 한 정수를 매개변수로 받아, 1부터 매개변수로 받은 수까지 중 홀수의 합을 리턴하는 메소드를 선언하고 사용해보세요.
    public static int num7(int g){

        int sum = 0;
        for (int i=1;i<=g;i++){
            if (i%2==1){
                sum += i;
            }

        }
        return sum;
    }

    //10 매개변수로 문자열 데이터 하나를 받아, 해당 문자열의 길이가 짝수 일 때는 true를 리턴하고,
    //홀수 일 때는 false를 리턴하는 메서드를 선언하고 사용해보세요.
    public static boolean word1(String b){

        // 1. 먼저 문자열의 길이를 알아낸다!
        int len = b.length();

        // 2. 그 길이가 짝수인지 확인한다!
        if (len % 2 == 0) return true;  // 짝수면 true!
        else return false; // 홀수면 false!

        //return b.length() % 2 == 0;
    }




}
