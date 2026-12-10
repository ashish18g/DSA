package ashish.btech.dsa.lc.medium;

public class LC150 {

    int pos;

    public int evalRPN(String[] tokens) {
        this.pos = tokens.length - 1;
        return eval(tokens);
    }

    private int eval(String[] t) {
        String token = t[this.pos--];
        if (token.equals("+")) {
            return eval(t) + eval(t);
        }
        if (token.equals("-")) {
            return -eval(t) + eval(t);
        }
        if (token.equals("*")) {
            return eval(t) * eval(t);
        }
        if (token.equals("/")) {
            int r = eval(t);
            return eval(t) / r;
        }
        return Integer.parseInt(token);
    }

    public static void main(String[] args) {
        LC150 blah = new LC150();
        System.out.println(blah.evalRPN(new String[] {"4", "13", "5", "/", "+"}));
    }
}
