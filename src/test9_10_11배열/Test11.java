package test9_10_11배열;

public class Test11 {
    //반복문을 이용하여 369게임에서 박수를 쳐야 하는 경우의 수를 순서대로 화면에 출력해라. 1~99까지만 한다.
    public static void main(String[] args) {
        int[] cc = new int[100];

        for (int i = 1;i<=99;i++){
            int cnt = 0;
            int ten = i/10;
            int one = i%10;

            if (ten == 3|| ten == 6|| ten == 9) cnt++;
            if (one == 3|| one == 6|| one == 9) cnt++;

            cc[i]=cnt;
        }
        for (int i=1;i<=99;i++){
            if (cc[i]==1) {
                System.out.println(i + " 박수 한번");
            }
            else if (cc[i]==2) {
                System.out.println(i + " 박수 두번");
            }
        }

    }
}
