import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[200001];
        int cur = 100000;

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            char d = sc.next().charAt(0);

            if (d == 'L') {
                for (int j = 0; j < x; j++) {
                    arr[cur - j] = 1;
                }
                cur -= x - 1;
            } else if (d == 'R') {
                for (int j = 0; j < x; j++) {
                    arr[cur + j] = 2;
                }
                cur += x - 1;
            }
        }

        int white = 0;
        int black = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                white++;
            } else if (arr[i] == 2) {
                black++;
            }
        }

        System.out.println(white + " " + black);
    }
}