package ashish.btech.dsa.lc.easy;

public class LC2000 {
    public String reversePrefix(String word, char ch) {
        String rev = "";
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == ch) {
                for (int j = i; j >= 0; j--) {
                    rev += word.charAt(j);
                }
                return rev.concat(word.substring(i + 1));
            }
        }
        return word;
    }

    public static void main(String[] args) {
        LC2000 blah = new LC2000();
        System.out.println(blah.reversePrefix("word", 'd'));
    }
}
