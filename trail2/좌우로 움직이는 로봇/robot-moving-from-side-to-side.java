import java.util.Scanner;

public class Main {
    public static int[] A = new int[2000001];
    public static int[] B = new int[2000001];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int timeA = 0;
        int timeB = 0;

        for (int i = 0; i < n; i++) {
            int t = sc.nextInt();
            char d = sc.next().charAt(0);

            int dir = (d == 'L') ? -1 : 1;

            for (int j = 0; j < t; j++) {
                A[timeA + 1] = A[timeA] + dir;
                timeA++;
            }
        }

        for (int i = 0; i < m; i++) {
            int t = sc.nextInt();
            char d = sc.next().charAt(0);

            int dir = (d == 'L') ? -1 : 1;

            for (int j = 0; j < t; j++) {
                B[timeB + 1] = B[timeB] + dir;
                timeB++;
            }
        }

        int maxTime = Math.max(timeA, timeB);

        for (int i = timeA + 1; i <= maxTime; i++) {
            A[i] = A[i - 1];
        }

        for (int i = timeB + 1; i <= maxTime; i++) {
            B[i] = B[i - 1];
        }

        int cnt = 0;

        for (int i = 1; i <= maxTime; i++) {
            if (A[i - 1] != B[i - 1] && A[i] == B[i]) {
                cnt++;
            }
        }

        System.out.println(cnt);
    }
}