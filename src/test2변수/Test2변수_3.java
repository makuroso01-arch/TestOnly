package test2변수;

public class Test2변수_3 {
    public static void main(String[] args) {
        //아래 그림과 같이(8번째 줄) int(정수)형 변수에 double(실수) 값을 넣으려고 하면 오류가 발생합니다.
        //오류가 나는 이유를 기술하고, 오류를 해결하기 위해서는 8번째 줄 코드를 어떻게 바꿔야 할지 작성하세요. 마
        //지막으로 오류가 안나게 코드를 변경하였다면 출력결과도 작성하세요.

        int num1;
        double num2 = 10.7;

        //num1 = num2;
        //num1은 정수이고 num2는 실수라서 num2가 num1보다 크다.
        //정수와 실수가 함께 쓰이면 정수는 실수로 변환 되지만 정수 아래 자리는 버려지므로
        //num1의 값은 10.0 num2의 값은 10.7이다. 10.0 = 10.7이 되므로 같지않아 오류가 난다.
        //실수인 num2를 강제로 정수로 변환시켜 같게 만든다. num2 앞에 소괄호를 쓰고 정수형 int를 써서 (int)num2로 만든다.
        num1 = (int)num2;
        System.out.println(num1);
        //결과 값은 10
    }
}
