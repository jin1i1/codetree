import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] A = new int[n][2];

        int[] t1 = new int[1000001];
        int[] t2 = new int[1000001];

        int time1 = 0;
        int time2 = 0;

        for (int i = 0; i < n; i++) {
            A[i][0] = sc.nextInt();
            A[i][1] = sc.nextInt();

            for (int j = 0; j < A[i][1]; j++) {
                time1++;
                t1[time1] = t1[time1 - 1] + A[i][0];
            }
        }
        int[][] B = new int[m][2];
        for (int i = 0; i < m; i++) {
            B[i][0] = sc.nextInt();
            B[i][1] = sc.nextInt();

            for (int j = 0; j < B[i][1]; j++) {
                time2++;
                t2[time2] = t2[time2 - 1] + B[i][0];
            }
        }
        
        int cnt = 0;
        int leader = 0;

        for (int i = 1; i <= time1; i++) {
            if (t1[i] > t2[i]) {
                if (leader == 2)
                    cnt++;
                leader = 1;
            }
            else if (t1[i] < t2[i]) {
                if (leader == 1)
                    cnt++;
                leader = 2;
            }
        }

        System.out.println(cnt);
    }
}