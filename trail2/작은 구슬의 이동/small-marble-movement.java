import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static int N = sc.nextInt();

    public static boolean inRange(int x, int y) {
        return (1 <= x && x <= N && 1 <= y && y <= N);
    }

    public static void main(String[] args) {
        int T = sc.nextInt();

        int R = sc.nextInt();
        int C = sc.nextInt();
        String D = sc.next(); // U,D,R,L : 위,아래,오른쪽,왼쪽

        int[] dx = new int[]{-1,1,0,0};
        int[] dy = new int[]{0,0,1,-1};
        
        int x = R;
        int y = C;
        int dir = 0;

        char command = D.charAt(0);
        if (command == 'U') {
                dir = 0;
            }
            else if (command == 'D') {
                dir = 1;
            }
            else if (command == 'R') {
                dir = 2;
            }             
            else if (command == 'L') {
                dir = 3;
            } 


        for (int i = 0; i < T; i++) {
            int nx = x + dx[dir];
            int ny = y + dy[dir];

            if(!inRange(nx, ny)) {
                if(dir % 2==0) {
                    dir++;
                }
                else {
                    dir--;
                }
                continue;
            }
            x = nx;
            y = ny;
        }
        System.out.print(x + " " + y);
    }
}


