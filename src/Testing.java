import java.util.Scanner;

public class Testing {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите первое целое число (a):");
        int a = scanner.nextInt();

        System.out.println("Введите второе целое число (b):");
        int b = scanner.nextInt();

        // Сравнение чисел
        System.out.println("\n Сравнение чисел");
        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

        // Арифметические действия
        System.out.println(" Результаты арифметических действий ");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        // Деление на ноль
        if (b != 0) {
            System.out.println("a / b = " + (a / b));
        } else {
            System.out.println("a / b: деление на ноль невозможно");
        }

        // Работа с двумя строками
        System.out.println("\n Сравнение строк ");
        System.out.println("Введите первую строку:");
        String str1 = scanner.next();

        System.out.println("Введите вторую строку:");
        String str2 = scanner.next();

        // Сравнение строк
        if (str1.equals(str2)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }

        //  Чётные числа из массива от 1 до 10
        System.out.println("\n Все чётные числа");
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        for (int number : numbers) {
            if (number % 2 == 0) {
                System.out.print(number + " ");
            }
        }
        System.out.println();

        scanner.close();
    }
}