package 제미나이문제;

public class Exception_Handling예외처리 {
}

//프로그램 실행 중 발생할 수 있는 예기치 못한 오류에 대비하여 프로그램의 비정상 종료를 막는 기법입니다.
// -try: 오류가 발생할 가능성이 있는 코드.
// -catch: 오류 발생 시 처리할 코드.
// -finally: 오류 여부와 상관없이 항상 실행될 코드.

//💡 활용 예시: 사용자 입력 및 계산
//0으로 나누는 상황 등 런타임 오류가 발생할 수 있는 곳에 적용합니다.

//public class ExceptionExample {
//    public static void main(String[] args) {
//        try {
//            int result = 10 / 0; // 예외 발생!
//        }
//        catch (ArithmeticException e) {
//            System.out.println("오류 발생: 0으로 나눌 수 없습니다.");
//        }
//        finally {
//            System.out.println("계산 시도를 종료합니다.");
//        }
//    }
//}
