package ashish.btech.dsa.cf;

import java.util.Scanner;

public class CF1141B {

    public static int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    private static int updateBest(int n, int g, int best) {
        for (int p = 2; p * p <= n; p++) {
            if (n % p == 0) {
                while (n % p == 0) n /= p;
                int cand = p;
                int tempG = g;
                while (tempG % p == 0) {
                    cand *= p;
                    tempG /= p;
                }
                best = Math.min(best, cand);
            }
        }
        if (n > 1) {
            int cand = n;
            int tempG = g;
            while (tempG % n == 0) {
                cand *= n;
                tempG /= n;
            }
            best = Math.min(best, cand);
        }
        return best;
    }

    public static int findSmallestC(int a, int b) {
        if (a == b) return -1;
        int g = gcd(a, b);
        int best = Integer.MAX_VALUE;
        best = updateBest(a / g, g, best);
        best = updateBest(b / g, g, best);
        return best;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            int[] result = new int[t];
            for (int i = 0; i < t; i++) {
                int a = sc.nextInt();
                int b = sc.nextInt();
                result[i] = findSmallestC(a, b);
            }
            for (int i : result) {
                System.out.println(i);
            }
        }
    }
}
