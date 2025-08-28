import java.util.*;

public class TextCalculator {

    // Validate expression
    public static boolean validateExpression(String expr) {
        int balance = 0;
        char prev = ' ';

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);

            // valid characters check
            if (!Character.isDigit(ch) && "+-*/() ".indexOf(ch) == -1) {
                return false;
            }

            // parenthesis balance
            if (ch == '(') balance++;
            else if (ch == ')') balance--;

            if (balance < 0) return false; // closing before opening

            // operator check
            if ("+-*/".indexOf(ch) != -1 && "+-*/".indexOf(prev) != -1) {
                return false; // two operators together
            }
            if (ch != ' ') prev = ch;
        }

        return balance == 0;
    }

    // Evaluate expression with order of operations
    public static int evaluate(String expr) {
        expr = expr.replaceAll(" ", ""); // remove spaces

        // Handle parentheses
        while (expr.contains("(")) {
            int close = expr.indexOf(")");
            int open = expr.lastIndexOf("(", close);
            String inside = expr.substring(open + 1, close);
            int val = evaluate(inside);
            expr = expr.substring(0, open) + val + expr.substring(close + 1);
        }

        // Parse numbers and operators
        List<Integer> numbers = new ArrayList<>();
        List<Character> operators = new ArrayList<>();
        int i = 0;
        while (i < expr.length()) {
            if (Character.isDigit(expr.charAt(i))) {
                int j = i;
                while (j < expr.length() && Character.isDigit(expr.charAt(j))) j++;
                numbers.add(Integer.parseInt(expr.substring(i, j)));
                i = j;
            } else {
                operators.add(expr.charAt(i));
                i++;
            }
        }

        // Step 1: Handle * and /
        for (i = 0; i < operators.size(); i++) {
            char op = operators.get(i);
            if (op == '*' || op == '/') {
                int a = numbers.get(i);
                int b = numbers.get(i + 1);
                int result = (op == '*') ? a * b : a / b;
                numbers.set(i, result);
                numbers.remove(i + 1);
                operators.remove(i);
                i--;
            }
        }

        // Step 2: Handle + and -
        int result = numbers.get(0);
        for (i = 0; i < operators.size(); i++) {
            char op = operators.get(i);
            int b = numbers.get(i + 1);
            if (op == '+') result += b;
            else result -= b;
        }

        return result;
    }

    // Show step-by-step calculation
    public static void showSteps(String expr) {
        StringBuilder steps = new StringBuilder();
        steps.append("Original Expression: ").append(expr).append("\n");

        String temp = expr;
        while (temp.contains("(")) {
            int close = temp.indexOf(")");
            int open = temp.lastIndexOf("(", close);
            String inside = temp.substring(open + 1, close);
            int val = evaluate(inside);
            temp = temp.substring(0, open) + val + temp.substring(close + 1);
            steps.append("Solve parentheses: ").append(temp).append("\n");
        }

        steps.append("Final Result: ").append(evaluate(temp)).append("\n");
        System.out.println(steps.toString());
    }

    // Main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter expression to evaluate:");
        String expr = sc.nextLine();

        if (!validateExpression(expr)) {
            System.out.println("Invalid Expression!");
        } else {
            showSteps(expr);
        }
    }
}
