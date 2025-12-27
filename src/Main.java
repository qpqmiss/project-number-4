import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("=== 1. Порівняння дат ===");
        System.out.println("Введіть першу дату (день місяць рік):");
        int d1 = scan.nextInt();
        int m1 = scan.nextInt();
        int y1 = scan.nextInt();

        System.out.println("Введіть другу дату (день місяць рік):");
        int d2 = scan.nextInt();
        int m2 = scan.nextInt();
        int y2 = scan.nextInt();

        int dateVal1 = y1 * 10000 + m1 * 100 + d1;
        int dateVal2 = y2 * 10000 + m2 * 100 + d2;

        if (dateVal1 < dateVal2) {
            System.out.println("Перша дата раніша.");
        } else if (dateVal1 > dateVal2) {
            System.out.println("Друга дата раніша.");
        } else {
            System.out.println("Дати однакові.");
        }

        System.out.println("\n=== 2. Реверс числа ===");
        System.out.print("Введіть ціле число: ");
        int number = scan.nextInt();
        long reversed = 0;

        while (number != 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        System.out.printf("Результат: %010d%n", reversed);

        System.out.println("\n=== 3. Фільтр чисел (continue) ===");
        System.out.print("Введіть початок діапазону: ");
        int start = scan.nextInt();

        System.out.print("Введіть кінець діапазону: ");
        int end = scan.nextInt();

        System.out.print("Введіть просту цифру (1-9): ");
        int divider = scan.nextInt();

        System.out.print("Числа: ");
        for (int i = start; i <= end; i++) {
            if (i % divider == 0) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
}