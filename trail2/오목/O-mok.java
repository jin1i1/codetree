import java.util.Scanner;

public class Main {
    public static boolean inRange(int x, int y) {
        return 0 <= x && x < 19 && 0 <= y && y < 19;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[19][19];

        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 19; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int[] dx = {0, 1, 1, 1};
        int[] dy = {1, 0, 1, -1};

        for (int x = 0; x < 19; x++) {
            for (int y = 0; y < 19; y++) {
                if (arr[x][y] == 0)
                    continue;

                for (int dir = 0; dir < 4; dir++) {
                    int cnt = 1;
                    int nx = x;
                    int ny = y;

                    for (int k = 0; k < 4; k++) {
                        nx += dx[dir];
                        ny += dy[dir];

                        if (!inRange(nx, ny))
                            break;

                        if (arr[nx][ny] != arr[x][y])
                            break;

                        cnt++;
                    }

                    if (cnt == 5) {
                        System.out.println(arr[x][y]);
                        System.out.println(
                            (x + dx[dir] * 2 + 1) + " " +
                            (y + dy[dir] * 2 + 1)
                        );
                        return;
                    }
                }
            }
        }

        System.out.println(0);
    }
}