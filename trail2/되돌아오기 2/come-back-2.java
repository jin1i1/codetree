import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String commands = sc.next();

        int[] dx = new int[]{0, 1, 0, -1};
        int[] dy = new int[]{1, 0, -1, 0};

        int x = 0;
        int y = 0;
        int dir = 0;
        int ans = -1;

        for (int i = 0; i < commands.length(); i++) {
            char command = commands.charAt(i);

            if (command == 'L') {
                dir = (dir + 3) % 4;
            }
            else if (command == 'R') {
                dir = (dir + 1) % 4;
            }
            else if (command == 'F') {
                x += dx[dir];
                y += dy[dir];
            }

            if (x == 0 && y == 0) {
                ans = i + 1;
                break;
            }
        }

        System.out.print(ans);
    }
}
