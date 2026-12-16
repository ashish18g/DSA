package ashish.btech.dsa.cf;

import java.util.Scanner;

public class SmallestDifferingGcd {

    public static int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    public static int smallestPrimeFactor(int n) {
        if (n % 2 == 0) return 2;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return i;
        }
        return n;
    }

    public static int findSmallestC(int a, int b) {
        if (a == b) return -1;

        int g = gcd(a, b);
        int prod = (a / g) * (b / g);
        int p = smallestPrimeFactor(prod);

        int c = p;
        while (g % p == 0) {
            c *= p;
            g /= p;
        }
        return c;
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
