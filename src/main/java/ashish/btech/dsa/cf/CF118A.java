package ashish.btech.dsa.cf;

import java.util.Scanner;

public class CF118A {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String bruh = sc.nextLine();
            bruh = bruh.toLowerCase();
            String[] vowels = new String[] {"a", "e", "i", "o", "u", "y"};
            for (String a : vowels) {
                bruh = bruh.replaceAll(a, "");
            }
            StringBuilder finalStr = new StringBuilder();
            for (char a : bruh.toCharArray()) {
                finalStr.append('.');
                finalStr.append(a);
            }
            System.out.println(finalStr.toString());
        }
    }
}
