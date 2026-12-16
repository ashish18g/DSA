package ashish.btech.dsa.cf;

import java.util.Scanner;

public class CF1141A {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();

            StringBuilder out = new StringBuilder();
            while (t-- > 0) {
                int n = sc.nextInt();
                int x = sc.nextInt();

                int p = 0;
                int sumOrig = 0;
                int sumWithX = 0;

                for (int i = 0; i < n; i++) {
                    int a = sc.nextInt();
                    p = Math.max(p, a);
                    sumOrig += p;
                    sumWithX += Math.max(p, x);

                    int insertBegin = x + sumWithX;
                    int insertEnd = Math.max(p, x) + sumOrig;
                    int ans = Math.max(insertBegin, insertEnd);

                    if (i > 0) {
                        out.append(' ');
                    }
                    out.append(ans);
                }
                out.append('\n');
            }
            System.out.print(out);
        }
    }
}
