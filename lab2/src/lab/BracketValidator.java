package lab;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

public class BracketValidator {

    private static final Map<Character, Character> PAIRS = Map.of(
            ')', '(', '}', '{', ']', '['
    );

    public static boolean isBalanced(String input) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : input.toCharArray()) {
            if (PAIRS.containsValue(ch)) {              // açılış: ( { [
                stack.push(ch);
            } else if (PAIRS.containsKey(ch)) {         // kapanış: ) } ]
                if (stack.isEmpty()) return false;      // erken kapanış
                char top = stack.pop();
                if (top != PAIRS.get(ch)) return false; // eşleşmiyor
            }
            // başka karakterler varsa yok sayıyoruz (opsiyonel)
        }
        return stack.isEmpty(); // hiç açık parantez kalmadıysa dengeli
    }

    // Hızlı test
    public static void main(String[] args) {
        String[] tests = {
                "([]){}", "([)]", "(((", "())", "{[()()]}", "{[a+b]*(c+d)}", ""
        };
        for (String t : tests) {
            System.out.printf("%-12s -> %s%n", "\"" + t + "\"",
                    isBalanced(t));
        }
    }
}
