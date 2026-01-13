package test3자바연산자;

import java.util.Scanner;

public class Test3자바연산자_10 {
    public static void main(String[] args) {
        //국어, 영어, 수학 점수를 Scanner를 사용하여 입력받는다. (단, 국,영,수 점수는 0 ~ 100
        //점 사이라고 가정하고, 소수점 점수는 없다.) 아래의 결과와 동일한 결과가 나오도록 프로그램
        //을 작성하시오. (굵은 기울기체는 사용자가 입력하는 부분이다)
//        - 결과 -
//        국어점수 : 80
//        영어점수 : 90
//        수학점수 : 75
//        총점 : 245
//        평균 : 81.666666666667

        Scanner sc = new Scanner(System.in);

        int korScore, engScore, mathScore, totalScore;
        double avg;

        System.out.print("국어점수 : ");
        korScore = sc.nextInt();
        System.out.print("영어점수 : ");
        engScore = sc.nextInt();
        System.out.print("국어점수 : ");
        mathScore = sc.nextInt();

        totalScore = korScore + engScore + mathScore;
        avg = totalScore / 3.0;

        System.out.println("총점 : " + totalScore);
        System.out.println("평균 : " + avg);

    }
}

