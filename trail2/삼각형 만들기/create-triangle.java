import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] x = new int[n];
        int[] y = new int[n];

        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j || y[i] != y[j])
                    continue;

                for (int k = 0; k < n; k++) {
                    if (i == k || j == k || x[i] != x[k])
                        continue;

                    int width = Math.abs(x[i] - x[j]);
                    int height = Math.abs(y[i] - y[k]);

                    ans = Math.max(ans, width * height);
                }
            }
        }

        System.out.println(ans);
    }
}