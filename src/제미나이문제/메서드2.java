package 제미나이문제;

//임의의 정수를 매개변수로 받아, 만약 매개변수로 받은 정수가 90 이상이면 ‘A’, 70 이상이면
//‘B’, 그 외의 수가 들어오면 ‘C’를 리턴하는 메소드를 선언하고 사용해보세요.
//"만약 0보다 작은 마이너스 점수나, 100점이 넘는 숫자가 들어오면 어떡하지?"

public class 메서드2 {
    public static void main(String[] args) {
        System.out.println(num3(60));
    }

    public static String num3(int d){

        if (d > 100 || d < 0) return "점수 오류!";
        if (d>=90) return "A";
        else if (d>=70) return "B";
        else return "C";

    }

}
