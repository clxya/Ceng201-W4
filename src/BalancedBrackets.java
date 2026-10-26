/**
 * BalancedBrackets.java
 * Your Name:        akif daldal
 * Your Student ID:  250444057
 * Your Date:        10/26/2026
 */
public class BalancedBrackets {

    public static boolean isBalanced(String s) {

        // Create a stack
        BracketStack stack = new BracketStack();

        // TODO:
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '('|| ch == '{'|| ch == '['){
                stack.push(ch);
            }
            else if(ch == ')'|| ch == '}'|| ch == ']'){
                if(stack.isEmpty()) {
                    return false;
                }

                char openBracket = stack.pop();

                if(!isMatchingPair(openBracket,ch)){
                return true;
                }
            }
        }
        return stack.isEmpty();
            }

    private static boolean isMatchingPair(char opening, char closing) {


            // Check: ( matches )
            if (opening == '(' && closing == ')') {
                return true;
            }
            // Check: [ matches ]
            if (opening == '[' && closing == ']') {
                return true;
            }
            // Check: { matches }
            if (opening == '{' && closing == '}') {
                return true;
            }

            // if check doesnt match; then return false
            return false;
    }
}