import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] points = new int[m][2];

        for (int i = 0; i < m; i++) {
            points[i][0] = sc.nextInt();
            points[i][1] = sc.nextInt();
        }

        int[][] arr = new int[n][n];

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int i = 0; i < m; i++) {
            int x = points[i][0] - 1;
            int y = points[i][1] - 1;

            // 현재 칸 색칠하기
            arr[x][y] = 1;

            int cnt = 0;

            // 상하좌우 탐색
            for (int j = 0; j < 4; j++) {
                int nx = x + dx[j];
                int ny = y + dy[j];

                // 격자 범위 확인
                if (nx >= 0 && nx < n && ny >= 0 && ny < n) {
                    if (arr[nx][ny] == 1) {
                        cnt++;
                    }
                }
            }

            if (cnt == 3) {
                System.out.println(1);
            } else {
                System.out.println(0);
            }
        }
    }
}