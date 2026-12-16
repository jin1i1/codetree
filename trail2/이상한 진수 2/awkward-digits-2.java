import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();

        char[] arr = a.toCharArray();
        int maxNum = 0;

        for (int i = 0; i < arr.length; i++) {
            char temp = arr[i];

            // 한 자리의 숫자 바꾸기
            if (arr[i] == '0')
                arr[i] = '1';
            else
                arr[i] = '0';

            // 2진수를 10진수로 변환
            int num = 0;
            for (int j = 0; j < arr.length; j++) {
                num = num * 2 + (arr[j] - '0');
            }

            maxNum = Math.max(maxNum, num);

            // 원래 숫자로 복구
            arr[i] = temp;
        }

        System.out.println(maxNum);
    }
}