package test9_10_11배열;

import java.util.Scanner;

public class Test9_12 {
    public static void main(String[] args) {
        //12 간단한 성적처리 시스템을 만들어보자. 국어, 영어, 수학점수를 입력받아 각과목에 대한
        //점수 및 총점, 평균을 출력하는 프로그램을 만들어보자. 반드시 배열을 사용하도록 한다.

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

}
