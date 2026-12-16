package ashish.btech.dsa.cf;

import java.util.Scanner;

public class CF197A {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            int[] passCounts = new int[t];
            for (int i = 0; i < t; i++) {
                int n = sc.nextInt();
                sc.nextLine();
                String typedPass = sc.nextLine();
                char prev = '\u0000';
                boolean alrAdded = false;
                int count = 0;
                for (char a : typedPass.toCharArray()) {
                    if (prev == '\u0000') {
                        prev = a;
                        continue;
                    }
                    if (a == prev && !alrAdded) {
                        count++;
                        alrAdded = true;
                    } else if (a != prev) {
                        alrAdded = false;
                        prev = a;
                    }
                }
                passCounts[i] = count;
            }
            for (int a : passCounts) {
                System.out.println(a);
            }
        }
    }
}
