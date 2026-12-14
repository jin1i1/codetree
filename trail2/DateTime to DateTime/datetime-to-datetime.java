import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(); //일
        int B = sc.nextInt(); //시
        int C = sc.nextInt(); //분
        
        int day = (A - 11) * 1440;
        int hour = (B - 11) * 60;

        int res = day + hour + (C - 11);

        if (res < 0) {
            System.out.print(-1);
        } else {
            System.out.print(res);
        }
    }
}