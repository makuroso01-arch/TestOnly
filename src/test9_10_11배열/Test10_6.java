package test9_10_11배열;

public class Test10_6 {
    public static void main(String[] args) {
        //주어진 배열의 항목에서 최대값을 구하라.(for문 사용)

        int max = 0; //int max = array[0]이 더 선호되는 조건임.
        int[] array = {1, 5, 3, 8, 2};


        //잊지말자!! i는 방번호, array[i]는 방 안의 값!!
        for (int i=0;i<array.length;i++){
            if (array[i]>max){
                max = array[i];
            }
        }
        System.out.println("max: " + max);

        //주어진 배열의 항목에서 최소값 구하기
        int[] array1 = {1, 5, 3, 8, 2};
        int min = array1[0];

        for (int i=0;i<array1.length;i++){
            if (array1[i]<min){
                min = array1[i];
            }
        }
        System.out.println("min: " + min);
    }
}

//왜 이렇게 써야 할까요? (다시 복습!)
//array.length: 배열의 크기가 5개니까, 0번부터 4번 방까지 끝까지 가보라는 뜻입니다.
//if (array[i] > max): "지금 이 방에 있는 숫자가 내가 가진 max보다 크니?"라고 물어보는 거예요.
// - i가 0일 때: 1 > 0? (Yes) → max = 1
// - i가 1일 때: 5 > 1? (Yes) → max = 5
// - i가 2일 때: 3 > 5? (No) → 통과
// - i가 3일 때: 8 > 5? (Yes) → max = 8
// - i가 4일 때: 2 > 8? (No) → 통과
//
//💡 하나만 더 알려드리는 "지혜"
//이 문제에서는 max = 0으로 시작했지만, 실무에서는 배열의 첫 번째 값을 가져오는 int max = array[0];을 더 선호한다는 점!
// (만약 배열에 음수만 가득하다면 0이 최고점이 되는 사고를 막기 위해서예요.)
//하지만 이 연습문제의 의도는 **"0보다 큰 놈들을 차례대로 비교해서 1등을 가려낼 수 있니?"**를 묻는 것이니 위 코드가 가장 정확한 정답입니다.