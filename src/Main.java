import java.util.Arrays;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            Arrays.sort(a);

            int cnt = 0;
            for (int i = 0; i < n; i++) {
                if (a[i] != a[n - 1 - i]) {
                    cnt++;
                }
            }

            System.out.println(cnt / 2);
        }

        scanner.close();
    }
}