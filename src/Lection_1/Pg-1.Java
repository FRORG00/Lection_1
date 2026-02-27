import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите трехзначное положительное число: ");
        int number = scanner.nextInt();

        if (number >= 100 && number <= 999) {
            int hundreds = number / 100;
            int tens = (number / 10) % 10;
            int units = number % 10;


            if (number > 500) {
                int newNumber = units * 100 + tens * 10 + hundreds;
                System.out.println("Исходное число: " + number);
                System.out.println("Результат (перестановка сотен и единиц): " + newNumber);
            } else {
                int newNumber = hundreds * 100 + units * 10 + tens;
                System.out.println("Исходное число: " + number);
                System.out.println("Результат (перестановка десятков и единиц): " + newNumber);
            }
        } else {
            System.out.println("Ошибка: число должно быть трехзначным (от 100 до 999)");
        }

        scanner.close();
    }
}