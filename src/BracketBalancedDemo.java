/**
 * BracketBalancedDemo.java
 * Your Name:        akif daldal
 * Your Student ID:  250444057
 * Your Date:        10/26/2026
 */
public class BracketBalancedDemo {

    public static void main(String[] args) {

        String[] expressions = {
                "[{()}]",
                "[()()]{}",
                "([]",
                "([{]})",
                "abc{defg(ijk)l[mn]op}qr",
                "a(bc)def]"
        };

        for (String expression : expressions) {

            boolean result = BalancedBrackets.isBalanced(expression);

            System.out.println(expression + " -> " + result);
        }
    }
}