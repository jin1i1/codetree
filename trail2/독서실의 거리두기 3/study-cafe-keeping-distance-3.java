import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
                    int n = sc.nextInt();
                            char[] arr = sc.next().toCharArray();

                                    int ans = 0;

                                            for (int i = 0; i < n; i++) {
                                                        if (arr[i] == '1')
                                                                        continue;

                                                                                    // 빈 좌석에 새로운 사람 앉히기
                                                                                                arr[i] = '1';

                                                                                                            int minDist = n;
                                                                                                                        int prev = -1;

                                                                                                                                    for (int j = 0; j < n; j++) {
                                                                                                                                                    if (arr[j] == '1') {
                                                                                                                                                                        if (prev != -1) {
                                                                                                                                                                                                minDist = Math.min(minDist, j - prev);
                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                        prev = j;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                                                                ans = Math.max(ans, minDist);

                                                                                                                                                                                                                                                                                            // 원래 상태로 복구
                                                                                                                                                                                                                                                                                                        arr[i] = '0';
                                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                                        System.out.println(ans);
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            }