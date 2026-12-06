package practice22;

public class RpnCalculator {
    public double evaluate(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Пустое выражение");
        }

        String[] tokens = expression.strip().split("(?U)\\s+");
        ArrayStack stack = new ArrayStack(tokens.length);

        for (String token : tokens) {
            switch (token) {
                case "+":
                case "-":
                case "*":
                case "/":
                    double right = stack.pop();
                    double left = stack.pop();
                    stack.push(apply(token, left, right));
                    break;
                default:
                    stack.push(parseNumber(token));
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("В выражении остались лишние операнды");
        }
        return stack.pop();
    }

    private double apply(String operation, double left, double right) {
        switch (operation) {
            case "+":
                return left + right;
            case "-":
                return left - right;
            case "*":
                return left * right;
            case "/":
                if (right == 0) {
                    throw new ArithmeticException("Деление на ноль");
                }
                return left / right;
            default:
                throw new IllegalArgumentException("Неизвестная операция " + operation);
        }
    }

    private double parseNumber(String token) {
        try {
            double number = Double.parseDouble(token);
            if (Double.isFinite(number)) {
                return number;
            }
        } catch (NumberFormatException ignored) {
            
        }
        throw new IllegalArgumentException("Некорректное число: " + token);
    }
}
