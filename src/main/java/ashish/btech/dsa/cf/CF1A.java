package ashish.btech.dsa.cf;

import java.util.Scanner;

public class CF1A {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int a = sc.nextInt();
            long total = (long) (Math.ceil((double) n / a) * Math.ceil((double) m / a));
            System.out.println(total);
        }
    }
}
