import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int x = 0;
        int y = 0;
        int dirNum = 0;
        int time = 0;
        // 동, 남, 서, 북
        int[] dx = new int[]{1,  0, -1, 0};
        int[] dy = new int[]{0, -1,  0, 1};

        for (int i = 0; i < n; i++) {
            char direction = sc.next().charAt(0);
            int distance = sc.nextInt();
            
            if (direction == 'W') {
                dirNum = 2;
            }
            else if (direction == 'S') {
                dirNum = 1;
            }
            else if (direction == 'N') {
                dirNum = 3;
            }
            else if (direction == 'E') {
                dirNum = 0;
            }
        
            for (int j = 0; j < distance; j++) {
                x += dx[dirNum];
                y += dy[dirNum];
                time++;

                if (x == 0 && y == 0) {
                    System.out.print(time);
                    return;
                }
            }
        }
        System.out.print(-1);
    }
}