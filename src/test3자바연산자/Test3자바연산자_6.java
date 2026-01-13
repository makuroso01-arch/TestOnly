package test3자바연산자;

public class Test3자바연산자_6 {
    public static void main(String[] args) {
        //534 자루의 연필을 30명의 학생들에게 똑같은 개수로 나누어 줄때 학생당 몇 개를 가질 수 있고
        //최종적으로 몇 개가 남는지를 구하는 코드 입니다. (#1) 과 (#2)에 들어갈 알맞은 코드를 작성하세요.

        int pencils = 534;
        int students = 30;

        //학생 한 명이 가지는 연필 수
        int pencilsPerStudent = 534 / 30; //(#1)
        System.out.println(pencilsPerStudent);

        //남은 연필 수
        int pencilsLeft = 534 % 30; //(#2)
        System.out.println(pencilsLeft);
    }
}
