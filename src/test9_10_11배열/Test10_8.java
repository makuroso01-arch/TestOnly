package test9_10_11배열;

public class Test10_8 {
    public static void main(String[] args) {
        //길이가 100인 배열을 만들고 각 요소의 값을 1 ~ 100으로 변경하자. 그 후 배열에 들어간 수 중 소수만 출력해보자.
        //(소수란 1과 자신의 수로만 나누어 떨어지는 수이다. ex> 2,3,5,7..)

        int[] arr = new int[100];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;//방안의 값(arr[i]은 방(i) + 1. i가 0일 때 1, 99일 때 100이 저장됨
            //if문 안에서는 현재 검사 대상이 배열이기 때문에 정수 i가 아닌 방안의 값인 arr[i]를 쓰는거임.
            if (isPrimes(arr[i])) {// 방 번호 i가 아니라, 그 안의 값 arr[i]를 검사!
                System.out.println(arr[i] + " ");
            }
        }
    }

    public static boolean isPrimes(int n) {
        if (n < 2) return false; //소수는 1보다 큰 수이기 때문에 n < 2 일때 fales를 리턴함. 1은 소수가 아님.

        // 2부터 루트 n까지 나누어 떨어지는지 확인
        for (int i = 2; i * i <= n; i++) {//if의 조건에서 나누기 위해 나눌값i는 최소 2부터 시작해야함.
            if (n % i == 0) return false;
        }
        return true;
    }
}

