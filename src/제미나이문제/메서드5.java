package 제미나이문제;
//정수형 배열을 매개변수로 받아 배열의 모든 요소 중 최소값을 리턴하는 메소드를 만들고 호출해 보세요.
public class 메서드5 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int result = num(arr);
        System.out.println("최소값: " + result);
    }
    public static int num(int[] e){
        int min = e[0];
        for (int i=0; i<e.length;i++){
            if (e[i]<min){
                min = e[i];
            }
        }
        return min;
    }
}
