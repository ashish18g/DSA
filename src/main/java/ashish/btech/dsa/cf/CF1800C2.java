package ashish.btech.dsa.cf;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

public class CF1800C2 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            long[] armies = new long[n];
            for (int i = 0; i < n; i++) {
                PriorityQueue<Integer> bonusDeck = new PriorityQueue<>(Collections.reverseOrder());
                long armyStrength = 0;
                for (int j = Integer.parseInt(sc.next()); j > 0; j--) {
                    int card = Integer.parseInt(sc.next());
                    if (card == 0) {
                        if (!bonusDeck.isEmpty()) armyStrength += bonusDeck.poll();
                    } else {
                        bonusDeck.add(card);
                    }
                }
                armies[i] = armyStrength;
            }
            for (long a : armies) {
                System.out.println(a);
            }
        }
    }
}
