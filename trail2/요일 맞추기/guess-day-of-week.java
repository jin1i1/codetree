import java.util.Scanner;
public class Main {
    public static int[] days = new int[]{
        0, 31, 28, 31, 30, 31, 30,
        31, 31, 30, 31, 30, 31
    };

    public static int getDays(int m, int d) {
        int total = 0;

        for (int i = 1; i < m; i++) {
            total += days[i];
        }

        total += d;

        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1 = sc.nextInt();
        int d1 = sc.nextInt();
        int m2 = sc.nextInt();
        int d2 = sc.nextInt();

        String[] week = new String[]{
            "Mon", "Tue", "Wed", "Thu",
            "Fri", "Sat", "Sun"
        };

        int diff = getDays(m2, d2) - getDays(m1, d1);

        int index = (diff % 7 + 7) % 7;

        System.out.println(week[index]);
    }
}