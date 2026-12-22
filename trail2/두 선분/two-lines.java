import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x1 = sc.nextInt();
        int x2 = sc.nextInt();
        int x3 = sc.nextInt();
        int x4 = sc.nextInt();
        
        int[] arr1 = new int [101];
        int[] arr2 = new int [101];

        for (int i = x1; i <= x2; i++) {
            arr1[i] = 1;
        }
        for (int i = x3; i <= x4; i++) {
            arr2[i] = 1;
        }

        boolean check = false;

        for (int i = 1; i <= 100; i++) {
            if (arr1[i] == 1 && arr2[i] == 1) {
                check = true;
                break;
            }
        }

        if (check) {
            System.out.println("intersecting");
        } else {
            System.out.println("nonintersecting");
        }
    }
}