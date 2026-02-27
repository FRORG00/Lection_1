public class Main {
    public static void main(String[] args) {
        System.out.println("Трехзначные числа, которые:");
        System.out.println("1. Заканчиваются на 0");
        System.out.println("2. Сумма нечетных делителей числа тоже заканчивается на 0");
        System.out.println("--------------------------------------------------------");

        int count = 0;

        for (int number = 100; number <= 990; number += 10) {

            int sumOddDivisors = 0;

            for (int i = 1; i * i <= number; i++) {
                if (number % i == 0) {
                    if (i % 2 != 0) {
                        sumOddDivisors += i;
                    }

                    int pairedDivisor = number / i;
                    if (pairedDivisor != i && pairedDivisor % 2 != 0) {
                        sumOddDivisors += pairedDivisor;
                    }
                }
            }

            if (sumOddDivisors % 10 == 0) {
                System.out.println("Число: " + number +
                        ", сумма нечетных делителей: " + sumOddDivisors);
                count++;
            }
        }

        System.out.println("--------------------------------------------------------");
        System.out.println("Всего найдено чисел: " + count);
    }
}