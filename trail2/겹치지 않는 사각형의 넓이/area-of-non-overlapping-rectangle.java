import java.util.Scanner;

public class Main {
    public static final int OFFSET = 1000;
    public static final int MAX = 2000;
    public static int[][] arr = new int[MAX][MAX];

    public static void paint(int x1, int y1, int x2, int y2, int num) {
        for (int i = x1; i < x2; i++) {
            for (int j = y1; j < y2; j++) {
                arr[i + OFFSET][j + OFFSET] = num;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ax1 = sc.nextInt();
        int ay1 = sc.nextInt();
        int ax2 = sc.nextInt();
        int ay2 = sc.nextInt();
        int bx1 = sc.nextInt();
        int by1 = sc.nextInt();
        int bx2 = sc.nextInt();
        int by2 = sc.nextInt();
        int mx1 = sc.nextInt();
        int my1 = sc.nextInt();
        int mx2 = sc.nextInt();
        int my2 = sc.nextInt();

        paint(ax1, ay1, ax2, ay2, 1);
        paint(bx1, by1, bx2, by2, 1);
        paint(mx1, my1, mx2, my2, 0);

        int cnt = 0;

        for (int i = 0; i < MAX; i++) {
            for (int j = 0; j < MAX; j++) {
                if (arr[i][j] == 1)
                    cnt++;
            }
        }

        System.out.println(cnt);
    }
}