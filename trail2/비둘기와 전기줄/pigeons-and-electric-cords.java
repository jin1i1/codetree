import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int[] position = new int[11];
        Arrays.fill(position, -1);

        int cnt = 0;

        for (int i = 0; i < N; i++) {
            int pigeon = sc.nextInt();
            int moveDir = sc.nextInt();

            if (position[pigeon] != -1 
                && position[pigeon] != moveDir) {
                cnt++;
            }
            position[pigeon] = moveDir;
        }
        System.out.println(cnt);
    }
}