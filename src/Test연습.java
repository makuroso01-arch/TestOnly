import java.util.Scanner;

public class Test연습 {
    public static void main(String[] args) {
//9-1
//    1. 다음을 읽고 배열생성 코드를 작성해 보아라.
//     1) 정수를 3개 저장할 수 있는 배열
//     2) 실수를 5개 저장할 수 있는 배열
//     3) 문자열을 10개 저장할 수 있는 배열
//     4) 1,5,10을 초기값으로 저장된 배열
//     5) “자바”, “c언어”, “파이썬”이 초기값으로 저장된 배열

//        int[] arr = new int[3];
//        double[] arr1 = new double[5];
//        String[] arr2 = new String[10];
//        int[] arr3 = {1,5,10};
//        String[] arr4 = {"자바", "c언어", "파이썬"};

//9-5
//        int[] arr = new int[5];
//
//        System.out.println(arr[2]);
//        System.out.println(arr[4]);

//9-6
//        int[] arr = new int[10];
//
//        for (int i=0;i<arr.length;i++){
//            System.out.println(arr[i]);
//        }

//9-7
//        int[] arr = new int[10];
//
//        for (int i=0;i<arr.length;i++){
//            arr[i] = 3;
//        }
//        for (int i=0;i<=arr.length;i++){
//            System.out.println(arr[i]);
//        }

//9-8
//        int[] arr = new int[10];
//
//        for (int i=0;i<arr.length;i++){
//            arr[i] = i + 1;
//        }
//        for (int i=0;i<arr.length;i++){
//            System.out.println(arr[i]);
//        }

//9-9
//        int[] arr = {1,5,7};
//        int sum = 0;
//
//        for (int i=0;i<arr.length;i++){
//            sum = sum + arr[i];
//        }
//        System.out.println(sum);

//9-10
//        Scanner sc = new Scanner(System.in);
//        int[] arr = new int[5];
//
//        for (int i=0;i<arr.length;i++){
//            arr[i] = sc.nextInt();
//        }
//        for (int i=0;i<arr.length;i++){
//            System.out.print(arr[i] + " ");
//        }

//9-11
//        int[] arr = {1,2,3,4,5,6,7,8};
//        int cnt=0;
//
//        //풀이1
//        for (int i=0;i<arr.length;i++){
//            if (arr[i]%2==0){
//                cnt++;
//            }
//        }
//        System.out.println(cnt);
//        //풀이2
//        for (int num : arr){
//            if (num%2==0){
//                cnt++;
//            }
//        }
//        System.out.println(cnt);

//9-12
        int[] score = new int[3];
        int sum = 0;
        double avg = 0;

        Scanner sc = new Scanner(System.in);
        System.out.print("국어점수: ");
        score[0] = sc.nextInt();
        System.out.print("영어점수: ");
        score[1] = sc.nextInt();
        System.out.print("수학점수: ");
        score[2] = sc.nextInt();

        for (int i = 0; i < score.length; i++) {
            sum = sum + score[i];
        }
        System.out.println("총점: " + sum);
        for (int i = 0; i < score.length; i++) {
            avg = (double) sum / 3;
        }
        System.out.println("평균: " + avg);

    }






    //8-6
//    public static void main(String[] args) {
//        for (int i=2;i<=30;i++){
//            if (isPriems(i)){
//                System.out.print(i + " ");
//            }
//        }
//
//    }
//    public static boolean isPriems(int n){
//        if (n<2) return false;
//        for (int i=2;i*i<=n;i++){
//            if (n%i==0) return false;
//        }
//        return true;
//    }
}
