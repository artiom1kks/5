import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Практическая работа №5
 * Вариант 20
 * Использование стандартных математических операций
 *
 * Вычислить функцию:
 * f(x) = { sin(x)      при x ∈ [0, 2)
 *        { 2e^(ax)     при x = 2
 *        { (bx + a)^(-1) при x ∈ (2, 8)
 */
public class Task5Variant20 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=".repeat(70));
        System.out.println("Практическая работа №5 - Вариант 20");
        System.out.println("Использование стандартных математических операций");
        System.out.println("=".repeat(70));
        System.out.println();

        System.out.println("Функция:");
        System.out.println("       { sin(x)        при x ∈ [0, 2)");
        System.out.println("f(x) = { 2e^(ax)       при x = 2");
        System.out.println("       { (bx + a)^(-1) при x ∈ (2, 8)");
        System.out.println();

        double a = 0, b = 0, x = 0;
        boolean validInput = true;

        try {
            // Ввод параметра a
            System.out.print("Введите значение параметра a: ");
            if (!sc.hasNextDouble()) {
                System.out.println("❌ Ошибка: введите число!");
                sc.nextLine();
                validInput = false;
            } else {
                a = sc.nextDouble();
            }

            if (!validInput) {
                sc.close();
                return;
            }

            // Ввод параметра b
            System.out.print("Введите значение параметра b: ");
            if (!sc.hasNextDouble()) {
                System.out.println("❌ Ошибка: введите число!");
                sc.nextLine();
                validInput = false;
            } else {
                b = sc.nextDouble();
            }

            if (!validInput) {
                sc.close();
                return;
            }

            // Ввод x
            System.out.print("Введите значение x: ");
            if (!sc.hasNextDouble()) {
                System.out.println("❌ Ошибка: введите число!");
                sc.nextLine();
                validInput = false;
            } else {
                x = sc.nextDouble();
            }

            if (!validInput) {
                sc.close();
                return;
            }

            // Проверка области определения
            if (x < 0 || x > 8) {
                System.out.println();
                System.out.println("❌ Ошибка: x должен быть в диапазоне [0, 8]");
                System.out.println("Введённое значение: " + x);
                sc.close();
                return;
            }

            double result = 0;

            System.out.println();
            System.out.println("=".repeat(70));
            System.out.printf("Параметры: a = %.4f, b = %.4f, x = %.4f%n", a, b, x);
            System.out.println();

            // Вычисление в зависимости от значения x
            if (x >= 0 && x < 2) {
                // f(x) = sin(x)
                result = Math.sin(x);
                System.out.printf("✓ x = %.4f ∈ [0, 2)%n", x);
                System.out.printf("Формула: f(x) = sin(x)%n");
                System.out.printf("f(%.4f) = sin(%.4f) = %.6f%n", x, x, result);

            } else if (Math.abs(x - 2) < 1e-9) {
                // f(x) = 2e^(ax)
                result = 2 * Math.exp(a * x);
                System.out.printf("✓ x = %.4f (точное значение 2)%n", x);
                System.out.printf("Формула: f(x) = 2e^(ax)%n");
                System.out.printf("f(%.4f) = 2 * e^(%.4f * %.4f) = 2 * e^%.4f = %.6f%n",
                        x, a, x, a * x, result);

            } else if (x > 2 && x <= 8) {
                // f(x) = (bx + a)^(-1) = 1 / (bx + a)
                double denominator = b * x + a;

                if (Math.abs(denominator) < 1e-10) {
                    System.out.printf("❌ Ошибка: знаменатель равен нулю!%n");
                    System.out.printf("bx + a = %.4f * %.4f + %.4f = %.6f%n", b, x, a, denominator);
                    sc.close();
                    return;
                }

                result = 1.0 / denominator;
                System.out.printf("✓ x = %.4f ∈ (2, 8]%n", x);
                System.out.printf("Формула: f(x) = (bx + a)^(-1) = 1/(bx + a)%n");
                System.out.printf("f(%.4f) = 1 / (%.4f * %.4f + %.4f) = 1 / %.6f = %.6f%n",
                        x, b, x, a, denominator, result);
            }

            System.out.println();
            System.out.println("=".repeat(70));
            System.out.printf("РЕЗУЛЬТАТ: f(%.4f) = %.6f%n", x, result);
            System.out.println("=".repeat(70));

        } catch (Exception e) {
            System.out.println("❌ Критическая ошибка: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
