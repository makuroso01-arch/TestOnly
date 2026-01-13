package 제미나이문제;
//1부터 20까지 숫자가 담긴 배열이 있습니다. 이 배열을 반복문으로 돌면서 isEven 메서드를 사용해 짝수만 골라내어 그 합계를 구해보세요.
public class 메서드4 {
//    public static void main(String[] args) {
//        int[] numbers = new int[20];
//
//        for (int i=0;i<20;i++){
//            numbers[i]=i+1;
//        }
//
//        int sum=0;
//
//        for (int i=0;i<20;i++){
//            if (isEven(numbers[i])){
//                sum = sum + numbers[i];
//            }
//        }
//        System.out.println("1~20까지 숫자 중 짝수의 합: " + sum);
//    }
//    public static boolean isEven(int c){
//        if (c%2==0) return true;
//        else return false;
//    }

    //실무형 코드
    public class ArchitectureEx {
        // 깐부 1: 짝수 판별 전문가
        public static boolean isEven(int n) { return n % 2 == 0; }

        // 깐부 2: 배열에서 짝수 합만 구해주는 전문가
        public static int getEvenSum(int[] arr) {
            int sum = 0;
            for (int num : arr) {
                if (isEven(num)) sum += num;
            }
            return sum;
        }

        public static void main(String[] args) {
            int[] data = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20}; // 준비

            int result = getEvenSum(data); // 지시: "야, 짝수 합 구해와!"

            System.out.println(result); // 발표
        }
    }


//    🏗️ 실무형 코드가 추구하는 3대 원칙
//    실무에서 왜 그렇게 메서드를 쪼개는지 딱 3가지만 기억해두시면 나중에 메서드 문제를 풀 때 훨씬 이해가 빠르실 거예요.
//
//      1. 가독성: main 메서드만 읽어도 "아, 데이터를 가져와서(getData), 합계를 구하고(calculate), 출력(print)하는구나!" 하고 소설 읽듯이 이해가 되어야 합니다.
//      2. 유지보수: 만약 출력 양식을 바꾸고 싶다면? printResult() 부품만 딱 꺼내서 수리하면 됩니다. 다른 곳은 건드릴 필요가 없죠.
//      3. 재사용: calculateSum()이라는 계산기는 나중에 다른 프로그램에서도 그대로 복사해서 쓸 수 있습니다.

}
