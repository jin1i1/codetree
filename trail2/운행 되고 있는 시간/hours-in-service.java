import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] A = new int[N];
        int[] B = new int[N];
        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
            B[i] = sc.nextInt();
        }

        int maxTime = 0;

        for (int removed = 0; removed < N; removed++) {
            // 해고할 사람이 바뀔 때마다 시간표를 새로 만든다.
            boolean[] working = new boolean[1000];

            for (int j = 0; j < N; j++) {
                if (j == removed) {
                    continue;
                }

                for (int time = A[j]; time < B[j]; time++) {
                    working[time] = true;
                }
            }

            int totalTime = 0;
            for (int time = 0; time < working.length; time++) {
                if (working[time]) {
                    totalTime++;
                }
            }

            maxTime = Math.max(maxTime, totalTime);
        }

        System.out.println(maxTime);
    }
}