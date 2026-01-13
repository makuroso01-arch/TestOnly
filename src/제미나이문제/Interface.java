package 제미나이문제;

public class Interface {
}
interface Payment {
    void pay(int amount); // 규격 정의
}

class CardPayment implements Payment {
    public void pay(int amount) {
        System.out.println("카드로 " + amount + "원 결제합니다.");
    }
}

class KakaoPay implements Payment {
    public void pay(int amount) {
        System.out.println("카카오페이로 " + amount + "원 결제합니다.");
    }
}

//보통 인터페이스는 "이거 구현해!"라고 시키는 역할만 하지만, static 메서드를 사용하면 인터페이스가 직접 몸통을 가진 메서드를 가질 수 있습니다.
//interface Payment {
//    void pay(int amount); // 자식이 구현해야 함
//
//    // 인터페이스가 직접 가지는 공통 기능 (static)
//    static void printWelcome() {
//        System.out.println("결제 시스템에 오신 것을 환영합니다.");
//    }
//}

//기존의 클래스들을 망가뜨리지 않고 새로운 기능을 슬쩍 추가하고 싶다면 어떻게 할까요? 이때 **default**라는 키워드를 사용합니다. (Java 8부터 가능해졌어요!)
//interface Payment {
//    void pay(int amount);
//
//    // default를 붙이면 몸통 { }을 가질 수 있고,
//    // 구현 클래스들이 당장 구현하지 않아도 에러가 나지 않아요!
//    default void savePoint(int amount) {
//        System.out.println("기본 0.1% 포인트가 적립되었습니다.");
//    }
//}

//여기서 static 멤버와 비교해 보면 더 명확해져요.
// -savePoint() 같은 추상 메서드나 default 메서드는 결국 "결제 수단(객체)"이 하는 행동입니다.
// -반면에 지난번에 말씀드린 static 메서드는 "카드"나 "페이" 같은 개별 객체와 상관없이, 인터페이스 자체에 붙어 있는 기능이에요.
//
//예를 들어 Payment.checkNetwork() 같은 건 어떤 결제 수단이든 상관없이 네트워크 상태만 체크하는 기능으로 만들 때 static을 쓰면 좋겠죠?