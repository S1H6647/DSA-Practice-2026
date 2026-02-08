package expressions;

public class CalculatePostfix {

    static void main() {
        CalculatePostfix convert = new CalculatePostfix();

//        char[] expression = new char[]{'2', '3', '*', '4', '5', '*', '+', '6', '-'};
//        char[] expression = new char[]{'3', '6', '*', '2', '+'};
//        System.out.println(expression.length);
//        System.out.println("Final result: " + convert.evaluatePostfix(expression));

//        convert.infixToPostfix(new char[]{'2', '+', '3', '*', '4'});
        convert.infixToPostfix(new char[]{'5', '+', '(', '8', '+', '1', ')', '/', '3'});
    }

    int evaluatePostfix(char[] exp) {
        Stack stack = new Stack(exp.length);

        for (int i = 0; i < exp.length; i++) {
            char c = exp[i];

            if (Character.isDigit(c)) {
                stack.push(c - '0');
            } else {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                int result = perform(exp[i], operand1, operand2);
                stack.push((char) result);
            }
        }

        return stack.pop();
    }

    int perform(char expression, int op1, int op2) {
        return switch (expression) {
            case '+' -> op1 + op2;
            case '-' -> op1 - op2;
            case '*' -> op1 * op2;
            case '/' -> op1 / op2;
            default -> 0;
        };
    }

    void infixToPostfix(char[] infixExp) {
        int outputIndex = 0;
        char[] output = new char[infixExp.length];
        Stack stack = new Stack(infixExp.length);

        for (int i = 0; i < infixExp.length; i++) {
            char c = infixExp[i];
            if (Character.isDigit(c)) {
                output[outputIndex++] = c;
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    output[outputIndex++] = (char) stack.pop();
                }
                stack.pop();
            } else {
                while (!stack.isEmpty() && precedence(c) <= precedence((char) stack.peek())) {
                    output[outputIndex++] = (char) stack.pop();
                }
                stack.push(c);
            }
        }

        // 3. Empty the stack into the output
        while (!stack.isEmpty()) {
            output[outputIndex++] = (char) stack.pop();
        }

        // Create a clean array of exactly the right size for the evaluator
        char[] cleanPostfix = new char[outputIndex];
        System.arraycopy(output, 0, cleanPostfix, 0, outputIndex);

        System.out.println("Postfix Expression: " + String.valueOf(cleanPostfix));
        System.out.println("Final result: " + evaluatePostfix(cleanPostfix));
    }

    int precedence(char operator) {
        if (operator == '*' || operator == '/') {
            return 2;
        } else if (operator == '+' || operator == '-') {
            return 1;
        }
        return -1;
    }
}
