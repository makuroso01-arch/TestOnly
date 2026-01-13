package 제미나이문제;

public class 메서드1 {
    //사용자로부터 정수 n을 입력받아, 1부터 n까지의 합을 리턴하는 메서드를 만드세요
    public static void main(String[] args) {
        int result = num(4);
        System.out.println(result);
    }
    public static int num(int n){
        int sum = 0;

        for (int i=1;i<=n;i++){
            sum = sum + i;

        }
        return sum;
    }

}
