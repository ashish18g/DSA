package ashish.btech.dsa.lc.hard;

import java.util.ArrayDeque;

public class LC32 {

    public int longestValidParentheses(String s) {
        ArrayDeque<Integer> parenthesisIndices = new ArrayDeque<Integer>();
        parenthesisIndices.push(-1);
        int maxLength = 0;
        for (int trav = 0; trav < s.length(); trav++) {
            if (s.charAt(trav) == '(') {
                parenthesisIndices.push(trav);
            } else {
                parenthesisIndices.pop();
                if (parenthesisIndices.isEmpty()) {
                    parenthesisIndices.add(trav);
                } else {
                    maxLength = Math.max(maxLength, trav - parenthesisIndices.peek());
                }
            }
        }
        return maxLength;
    }
}
