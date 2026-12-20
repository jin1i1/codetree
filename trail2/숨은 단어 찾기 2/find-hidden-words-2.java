import java.util.Scanner;

public class Main {
    public static int n, m;

    public static boolean inRange(int x, int y) {
        return (0 <= x && x < n && 0 <= y && y < m);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();

        String[] arr = new String[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }

        int[] dx = {-1, 1, 0, 0, -1, -1, 1, 1};
        int[] dy = {0, 0, -1, 1, -1, 1, -1, 1};

        int cnt = 0;

        for (int x = 0; x < n; x++) {
            for (int y = 0; y < m; y++) {

                if (arr[x].charAt(y) != 'L')
                    continue;

                for (int dir = 0; dir < 8; dir++) {
                    int nx = x + dx[dir];
                    int ny = y + dy[dir];

                    int nx2 = x + dx[dir] * 2;
                    int ny2 = y + dy[dir] * 2;

                    if (inRange(nx, ny) && inRange(nx2, ny2)) {
                        if (arr[nx].charAt(ny) == 'E' &&
                            arr[nx2].charAt(ny2) == 'E') {
                            cnt++;
                        }
                    }
                }
            }
        }
        System.out.print(cnt);
    }
}