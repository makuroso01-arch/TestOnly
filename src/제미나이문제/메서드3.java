package 제미나이문제;

//만약 편의점에서 **"20세 미만(미성년자)이거나 70세 이상인 분들께는 우유를 무료로 드립니다"**라는 이벤트를 한다고 칠게요.
// 나이 변수를 age라고 할 때, 이 '무료 우유 대상자'를 가려내는 if문은 어떻게 쓰면 좋을까요?
// ($&&$를 써야 할까요, $||$를 써야 할까요? ㅎㅎ)


public class 메서드3 {
    public static void main(String[] args) {


    }

    public static String numAge(int age) {
        final int MAX_AGE = 120; // 120이라는 숫자에 '이름'을 붙여줌
        // 120 대신 MAX_AGE라는 이름을 사용
        if (age > MAX_AGE || age < 0) return "나이 범위 초과";

        if (age < 20) return "미성년자";
        else if (age >= 70) return "노인";
        else return "우유 못 드려요.";
    }
    }

