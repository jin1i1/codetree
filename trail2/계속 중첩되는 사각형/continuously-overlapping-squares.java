import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x1 = new int[n];
        int[] y1 = new int[n];
        int[] x2 = new int[n];
        int[] y2 = new int[n];
        for (int i = 0; i < n; i++) {
            x1[i] = sc.nextInt();
            y1[i] = sc.nextInt();
            x2[i] = sc.nextInt();
            y2[i] = sc.nextInt();
        }

        int[][] arr = new int[201][201];
        int offset = 100;

        for (int i = 0; i < n; i++) {
            for (int x = x1[i]; x < x2[i]; x++) {
                for (int y = y1[i]; y < y2[i]; y++) {
                    if (i % 2 == 0)
                        arr[x + offset][y + offset] = 1;
                    else
                        arr[x + offset][y + offset] = 2;
                }
            }
        }

        int cnt = 0;

        for (int i = 0; i < 201; i++) {
            for (int j = 0; j < 201; j++) {
                if (arr[i][j] == 2)
                    cnt++;
            }
        }

        System.out.println(cnt);
    }
}