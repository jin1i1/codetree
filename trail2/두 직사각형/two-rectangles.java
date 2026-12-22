import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();
        int a1 = sc.nextInt();
        int b1 = sc.nextInt();
        int a2 = sc.nextInt();
        int b2 = sc.nextInt();
        
        int[][] arr1 = new int [101][101];
        int[][] arr2 = new int [101][101];


        for (int i = x1; i <= x2; i++) {
            for (int j = y1; j <= y2; j++) {
                arr1[i][j] = 1;
            }
        }
        for (int i = a1; i <= a2; i++) {
            for (int j = b1; j <= b2; j++) {
                arr2[i][j] = 1;
            }
        }

        boolean check = false;

        for (int i = 1; i <= 100; i++) {
            for (int j = 1; j <= 100; j++) {
                if (arr1[i][j] == 1 && arr2[i][j] == 1) {
                    check = true;
                    break;
                }            
            }
        }

        if (check) {
            System.out.println("overlapping");
        } else {
            System.out.println("nonoverlapping");
        }
    }
}