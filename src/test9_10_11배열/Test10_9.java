package test9_10_11배열;

import java.util.Random;

import java.util.stream.IntStream;

public class Test10_9 {
    public static void main(String[] args) {
        //로또는 1 ~ 45의 수 중 랜덤한 수를 6개 고르는 것이다.
        //그리고 6개의 수들은 중복되지 않는 각기 다른 수를 가진다. 실제 로또처럼 중복 값은 없게 풀어보아라.
        int[] lotto = new int[6];


        //Stream API로 구현한 로직
        IntStream test; // 이 글자를 쓰는 순간 상단의 import 문이 진해집니다!
        System.out.println("이번 주 로또번호: ");

        new Random().ints(1, 46) // 1~45 사이의 무한한 랜덤 숫자 흐름 생성
                .distinct()               // 중복 제거 (내부적으로 알아서 검사함)
                .limit(6)                // 딱 6개만 끊기
                .sorted()                // (보너스) 보기 좋게 정렬
                .forEach(n -> System.out.print(n + " ")); // 출력

        //일반적인 for문
        for (int i=0; i<lotto.length;i++){
            lotto[i] = (int) (Math.random() * 45) + 1;
            // 2. 중복 검사 (검문소)
            for (int j=0; j < i;j++){//0번 방부터 현재 내 방(i) 바로 앞까지 검사
                if (lotto[i] == lotto[j]){// 3. "어? 너 아까 나온 애잖아!"
                    i--; // 4. 그럼 현재 방 번호를 하나 뒤로 백(Back)! (현재 방 무효. 다시 뽑으라는 뜻)
                    break; // 더 볼 필요도 없이 검문 탈출
                }
//                🔍 왜 i--를 할까요? (중요!)
//                   - 3번 방(i=3) 숫자를 뽑았는데 중복.
//                   - i--를 하면 i가 2가 됩니다.
//                   - 그런데 for문의 끝에서 i++가 실행되면서 다시 i는 3이 됩니다.
//                   - 결과적으로 3번 방을 다시 뽑게 되는 마법이 일어나는 거죠!
//                   - i: 현재 내가 숫자를 채워야 할 방 번호
//                   - j: "혹시 이미 채워진 방에 똑같은 게 있나?" 하고 돌아다니는 감시관
            }
        }
        System.out.println("이번 주 로또번호: ");
        for (int num : lotto){
            System.out.print(num +" ");
        }
//        //로또 기계 방식: 셔플(Shuffle) 알고리즘
//        public class LottoShuffle {
//            public static void main(String[] args) {
//                // 1. 1부터 45까지 숫자가 들어있는 '상자' 만들기
//                int[] ball = new int[45];
//                for (int i = 0; i < ball.length; i++) {
//                    ball[i] = i + 1; // [1, 2, 3, ..., 45] 채우기
//                }
//
//                // 2. 섞기 (Shuffle): 0번 공과 랜덤한 위치의 공을 100번쯤 맞바꾸기
//                for (int i = 0; i < 100; i++) {
//                    int n = (int)(Math.random() * 45); // 0~44 사이의 랜덤 지수
//
//                    // '치환(Swap)' 퍼즐 조각 (잠시 컵 하나를 빌려서 자리를 바꿈)
//                    int temp = ball[0];
//                    ball[0] = ball[n];
//                    ball[n] = temp;
//                }
//
//                // 3. 앞에서부터 6개만 딱 꺼내기
//                System.out.print("이번 주 추천 로또 번호: ");
//                for (int i = 0; i < 6; i++) {
//                    System.out.print(ball[i] + " ");
//                }
//            }
//        }
//        🧩 여기서 쓰인 새로운 퍼즐 조각: Swap (맞바꾸기)
//            이 코드의 핵심은 temp라는 변수를 사용해 두 값을 바꾸는 Swap 로직입니다.
//              *상황: A컵에는 콜라가, B컵에는 사이다가 있을 때 둘을 바꾸려면?
//               *해결: 비어있는 C컵(temp)이 필요합니다!
//                - temp에 A를 붓는다. (temp = ball[0])
//                - A에 B를 붓는다. (ball[0] = ball[n])
//                - B에 아까 둔 temp를 붓는다. (ball[n] = temp)
//        🔥 이 방식이 왜 더 좋을까요?
//           1. 중복 걱정이 0%: 원래 있던 45개를 섞기만 하니 중복 체크를 할 필요가 없습니다.
//           2. 코드 가독성: i-- 같은 복잡한 인덱스 조작 없이 흐름이 자연스럽습니다.
//           3. 확장성: 6개가 아니라 10개를 뽑고 싶으면 반복문 횟수만 10으로 바꾸면 끝납니다.
    }



}
