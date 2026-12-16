package ashish.btech.dsa.cf;

import java.util.Scanner;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class CF363B {
    public static void main(String[] args) {
        int minIndx = 1;
        int min = 0;
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int windowSize = sc.nextInt();
            BlockingQueue<Integer> prevs = new ArrayBlockingQueue<>(windowSize);
            for (int i = 0; i < windowSize; i++) {
                int num = sc.nextInt();
                min += num;
                prevs.add(num);
            }
            int curr = min;
            for (int i = windowSize; i < n; i++) {
                int num = sc.nextInt();
                curr += num - prevs.poll();
                prevs.add(num);
                if (min > curr) {
                    min = curr;
                    minIndx = i - windowSize + 2;
                }
            }
            System.out.println(minIndx);
        } catch (Exception e) {
            System.out.println(minIndx + " " + min);
        }
    }
}
