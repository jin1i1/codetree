import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
                    int x = sc.nextInt();

                            int time = 1;

                                    while (true) {
                                                int dist = 0;

                                                            for (int i = 1; i <= time; i++) {
                                                                            dist += Math.min(i, time - i + 1);
                                                                                        }

                                                                                                    if (dist >= x) {
                                                                                                                    break;
                                                                                                                                }

                                                                                                                                            time++;
                                                                                                                                                    }

                                                                                                                                                            System.out.println(time);
                                                                                                                                                                }
                                                                                                                                                                }