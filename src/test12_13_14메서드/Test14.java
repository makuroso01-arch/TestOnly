package test12_13_14메서드;

import java.util.Arrays;

public class Test14 {
    public static void main(String[] args) {

        //1
//        num(2);

        //2
//        num2(5);

        //3
//        int result = num3();
//        System.out.println("랜덤숫자: " + result);

        //4
//        num4(4);

        //4-1
//        int input = 4;
//        boolean result = num4(input);
//
//        if (result){
//            System.out.println(input + ": 짝수");
//        }
//        else System.out.println(input + ": 홀수");

        //5
//        int [] arr = {1,2,3,4};
//        num5(arr);

        //6
//        int[] arr = {1,2,3,4};
//        int resule = num6(arr);
//        System.out.println("최대값: " + resule);

        //7
//        String[] arr = {"미나", "커피", "자바"};
//        String result = word(arr);
//        System.out.println(result);

        //8
//        int[] arr1 = {1,2,3};
//        int[] arr2 = {4,5,6};
//        int[] result = num7(arr1,arr2);
//        for (int n : result){
//            System.out.print(n + " ");
//        }

        //9
//        int[] arr = {1,2,3,4,5,6};
//        int[] result = num8(arr);
//        for (int n : result){
//            System.out.println("홀수 뺀 정수: " + n);
//        }

        //10
//       int[] result = num9(2,5);
//        System.out.println("후 f: " +  result[0]  + " 후 f1: " + result[1]);

        //11
//        int[] box1 = {2};
//        int[] box2 = {3};
//
//        num10(box1, box2);
//        System.out.println("box1: " + box1[0] + " box2: " + box2[0]);

        //12
        //자바 도구 활용
        int[] arr = {1,2,3,4,5};
        num11(arr);
        System.out.println(Arrays.toString(arr));

        //생 코딩
//        // 1. 정수 배열(틀)을 하나 만듭니다.
//        int[] arr1 = {1, 5, 2, 8, 3};
//
//        // 2. 메서드에 이 '틀'을 통째로 넘깁니다. (금고 열쇠 전달!)
//        num11(arr1);
//
//        // 3. 도구(Arrays.toString) 없이 직접 하나씩 출력해서 확인해봅니다.
//        for (int i = 0; i < arr1.length; i++) {
//            System.out.print(arr1[i] + " "); // 8 5 3 2 1 출력
//        }
    }

    //1 정수 하나를 매개변수로 받아 해당 정수의 구구단을 출력하는 메소드를 만들고 호출해보세요.
    public static void num(int a){

        for (int i=1;i<=9;i++){
            System.out.println(a + " * " + i + " = " + (a*i));
        }
    }

    //2 정수 하나를 매개변수로 받아, 1 ~ 100까지의 수 중에서 매개변수로 받은 수의 배수를 출력하는
    //메소드를 만들고 호출해보세요.
    public static void num2(int b){
//        for (int i=1;i<=100;i++){
//            if (i%b==0){
//                System.out.print(i + " ");
//            }
//        }

        for (int i=b;i<=100;i+=b){//(초기값;조건식;증감식)
            System.out.print(i + " ");
        }
    }

    //3 Math.random() 메소드를 활용하여 1~ 50의 수 중 랜덤한 정수를 리턴하는 메소드를 만들고 호출해보자.
    public static int num3(){//랜덤숫자 리턴 문제는 매개변수를 비워둔다!!
        int randomNum = (int) (Math.random() *50) + 1;
        //랜덤식 공식은 절대 변하지 않는다.(int) (Math.random() * 개수) + 시작수 : 개수 = 끝수 - 시작수 + 1
        return randomNum;
    }

    //4 정수 하나를 매개변수로 받아, 매개변수가 짝수면 true, 홀수면 false를 리턴하는 메소드를 만들고 활용해보자.
    public static boolean num4(int c){
        if (c%2==0) {
            System.out.println("짝수입니다.");
            return true;
        }
        else {
            System.out.println("홀수입니다.");
            return false;
        }

        //4-1
//        return c % 2 == 0;
    }

    //5 정수형 배열을 매개변수로 받아 배열의 모든 요소를 출력하는 메소드를 만들고 호출하세요.
    public static void num5(int[] d){
//        for (int i=0;i<d.length;i++){
//            System.out.println(d[i] + i);
//        }
        for (int n : d){
            System.out.println(n);
        }

    }

    //6 정수형 배열을 매개변수로 받아 배열의 모든 요소 중 최대값을 리턴하는 메소드를 만들고 호출해 보세요.
    public static int num6(int[] e){
        int max=e[0];
        for (int i=0; i<e.length;i++){
           if (e[i]>max){
               max=e[i];
           }
        }
        return max;
    }

    //7 문자열 배열을 매개변수로 받아 배열에 저장된 모든 문자열을 나열하여 리턴하는 메소드를 만들고 호출해보세요.
    public static String word(String[] arr){
        String a1="";
        for (String n : arr){
            a1=a1+n;
        }
        return a1;
    }

    //8 정수형 배열 두 개를 매개변수로 받아 두 배열의 모든 요소를 갖는 새로운 배열을 리턴하는 메소드를 만들고 호출해보세요.
    public static int[] num7(int[] arr1,int[] arr2){
        int[] arr3 = new int[arr1.length + arr2.length];
        for (int i=0;i<arr1.length;i++){
            arr3[i] = arr1[i];
        }
        for (int i=0;i<arr2.length;i++){
            arr3[arr1.length+i]=arr2[i];
        }
        return arr3;
    }

    //9 정수형 배열 하나를 매개변수로 받아 배열의 요소 중 홀수를 제거한 새로운 배열을 리턴하는 메소드를 만들어보세요.
    public static int[] num8(int[] arr4) {
        int cnt = 0;
        for (int n : arr4) {
            if (n % 2 == 0) {
                cnt++;
            }
        }

        int[] arr5 = new int[cnt];
        int index = 0;
        for (int i = 0; i < arr4.length; i++) {
            if (arr4[i] % 2 == 0) {
                arr5[index] = arr4[i];
                index++;
            }
        }
        return arr5;
    }

    //10 매개변수로 두 정수를 받아, 두 정수의 값을 스위칭하는 메소드를 만들고 호출해보세요.
    public static int[] num9(int f, int f1){
        System.out.println("전 f: " + f + " 전 f1: " + f1);

        int f2 = f;
            f = f1;
            f1 = f2;

        return new int[]{f, f1};
    }

    //11 매개변수로 길이가 1인 두개의 정수형 배열을 받아, 두 정수의 값을 스위칭하는 메소드를 만들고 호출해보세요.
    public static void num10(int[] g, int[] g1){
        System.out.println("전 정수 g[0]: " + g[0] + " 전 정수 g1[0]: " + g1[0]);

        int g2 = g[0];
            g[0] = g1[0];
            g1[0] = g2;

        System.out.println("후 정수 g[0]: " + g[0] + " 후 정수 g1[0]: " + g1[0]);
    }

    //12 매개변수로 정수형 배열을 받아, 배열의 모든요소를 내림차순으로 바꾸는 메소드를 만들고 호출해보세요.
    public static void num11(int[] h){

        //자바 도구 활용
        Arrays.sort(h);

        for (int i=0;i<h.length/2;i++){
            int h1 = h[i];
                h[i] = h[h.length -1 - i];
                h[h.length -1 - i] = h1;

        }

        //생으로 코딩
        // 1. 첫 번째 칸부터 마지막 앞 칸까지 순서대로 자리를 정합니다.
//        for (int i = 0; i < h.length - 1; i++) {
//
//            // 2. 내 뒤에 있는 애들과 하나씩 비교해봅니다.
//            for (int j = i + 1; j < h.length; j++) {
//
//                // 3. 만약 내 뒤에(j) 나보다(i) 더 큰 놈이 있다면?
//                if (h[j] > h[i]) {
//                    // [스와핑!] 아까 배운 그 로직 그대로 자리를 바꿉니다.
//                    int temp = h[i];
//                    h[i] = h[j];
//                    h[j] = temp;
//                }
//            }
//        }


    }
}
