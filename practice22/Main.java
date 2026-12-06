package practice22;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите выражение в обратной польской записи, например 2 3 +");

        if (!input.hasNextLine()) {
            return;
        }

        try {
            System.out.println(new RpnCalculator().evaluate(input.nextLine()));
        } catch (IllegalArgumentException | IllegalStateException | ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
