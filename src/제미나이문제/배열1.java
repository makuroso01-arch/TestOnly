package 제미나이문제;

//📝 문제: 우리 반 성적표 만들기
//[조건]
//1. 학생 5명의 점수를 저장할 수 있는 길이가 5인 정수형 배열 scores를 생성하세요.
//2. 배열에 다음 점수들을 직접 하나씩 대입하세요: 80, 90, 75, 100, 95
//3. **향상된 for문(for-each)**을 사용하여 5명 점수의 총합을 구하세요.
//4. 총합을 이용해 평균 점수를 계산하고 출력하세요. (평균은 실수 타입인 double로 나오면 더 정확하겠죠?)


public class 배열1 {
    public static void main(String[] args) {
        int[] scores = {80, 90, 75, 100, 95};

        int sum = 0;
        // 향상된 for문으로 군더더기 없이 합계 구하기
        for (int num : scores) {
            sum += num;
        }

        // print를 써서 한 줄에 깔끔하게 보여주기
        System.out.print("총점은 " + sum + "점이고, ");

        double avg = (double) sum / scores.length;
        System.out.print("평균은 " + avg + "점입니다.");

        int max = scores[0]; // 1. 첫 번째 선수가 임시 챔피언! 일단 첫 번째 점수를 1등이라고 '가정'

        for (int num : scores) {//2. 모든 점수를 하나씩 꺼냄
            if ( num > max){//3.  만약 지금 꺼낸 점수(num)가 챔피언(max)보다 더 크다면?
                max = num;// 챔피언(max 자리)을 새롭게 교체!
            }
        }
        //5. 모든 경기가 끝나고 마지막 까지 벨트를 찬 사람 출력
        System.out.println("최고 점수는: " + max);
    }
}
