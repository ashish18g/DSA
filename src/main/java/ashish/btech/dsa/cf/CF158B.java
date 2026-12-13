package ashish.btech.dsa.cf;

import java.util.Scanner;

public class CF158B {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int a = 0, b = 0, c = 0;
            int cars = 0;
            for (int i = 0; i < n; i++) {
                switch (sc.nextInt()) {
                    case 1:
                        a++;
                        continue;
                    case 2:
                        b++;
                        continue;
                    case 3:
                        c++;
                        continue;
                    case 4:
                        cars++;
                        continue;
                }
            }
            if (a < c) {
                cars += c + b % 2 + b / 2;
            } else {
                cars += c + b / 2 + b % 2 + (int) Math.ceil((double) Math.max(a - c - (b % 2) * 2, 0) / 4);
            }
            System.out.println(cars);
        }
    }
}
