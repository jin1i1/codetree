import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        char[] dir = new char[n];

        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            dir[i] = sc.next().charAt(0);
        }

        int[] color = new int[200001];
        int[] white = new int[200001];
        int[] black = new int[200001];

        int cur = 100000;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < x[i]; j++) {

                if (dir[i] == 'L') {
                    white[cur]++;
                    color[cur] = 1;
                } else {
                    black[cur]++;
                    color[cur] = 2;
                }

                if (white[cur] >= 2 && black[cur] >= 2) {
                    color[cur] = 3;
                }

                if (j < x[i] - 1) {
                    if (dir[i] == 'L')
                        cur--;
                    else
                        cur++;
                }
            }
        }

        int w = 0, b = 0, g = 0;

        for (int i = 0; i < color.length; i++) {
            if (color[i] == 1)
                w++;
            else if (color[i] == 2)
                b++;
            else if (color[i] == 3)
                g++;
        }
        System.out.println(w + " " + b + " " + g);
    }
}