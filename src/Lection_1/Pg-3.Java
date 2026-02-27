import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int MAX_PEOPLE = 6;
        final int MAX_WEIGHT = 450;

        int peopleCount = 0;
        int totalWeight = 0;
        String stopReason = "Неизвестно";

        System.out.println("======================================================");
        System.out.println("ПРОГРАММА УПРАВЛЕНИЯ ЛИФТОМ");
        System.out.println("======================================================");
        System.out.println("Ограничения лифта:");
        System.out.println("• Максимум " + MAX_PEOPLE + " человек");
        System.out.println("• Максимум " + MAX_WEIGHT + " кг");
        System.out.println("------------------------------------------------------");
        System.out.println("Введите вес людей (в кг). Для завершения ввода");
        System.out.println("введите 0 или отрицательное число.");
        System.out.println("======================================================");

        while (true) {
            System.out.print("\nВес " + (peopleCount + 1) + "-го человека (кг): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка: необходимо ввести целое число!");
                scanner.next();
                continue;
            }

            int weight = scanner.nextInt();

            if (weight <= 0) {
                stopReason = "Ввод завершен досрочно пользователем";
                break;
            }

            if (weight < 20 || weight > 200) {
                System.out.println("Предупреждение: введенный вес (" + weight + " кг) выглядит нереалистичным для человека!");
                System.out.print("Все равно добавить? (y/n): ");
                String answer = scanner.next();
                if (!answer.equalsIgnoreCase("y")) {
                    continue;
                }
            }

            boolean wouldExceedPeople = (peopleCount + 1) > MAX_PEOPLE;
            boolean wouldExceedWeight = (totalWeight + weight) > MAX_WEIGHT;

            if (wouldExceedPeople || wouldExceedWeight) {
                if (wouldExceedPeople && wouldExceedWeight) {
                    stopReason = "Превышение максимального количества людей (" + MAX_PEOPLE +
                            ") и максимального веса (" + MAX_WEIGHT + " кг)";
                } else if (wouldExceedPeople) {
                    stopReason = "Превышение максимального количества людей (" + MAX_PEOPLE + ")";
                } else {
                    stopReason = "Превышение максимального веса (" + MAX_WEIGHT + " кг)";
                }

                if (wouldExceedPeople) {
                    System.out.println("✗ Отказ: лифт может вместить не более " + MAX_PEOPLE + " человек");
                }
                if (wouldExceedWeight) {
                    System.out.println("✗ Отказ: вес этого человека (" + weight + " кг) + текущий вес (" +
                            totalWeight + " кг) = " + (totalWeight + weight) +
                            " кг, что превышает лимит " + MAX_WEIGHT + " кг");
                }
                break;
            } else {
                peopleCount++;
                totalWeight += weight;
                System.out.println("✓ Человек добавлен. Текущее количество: " + peopleCount +
                        ", общий вес: " + totalWeight + " кг");

                int remainingPeople = MAX_PEOPLE - peopleCount;
                int remainingWeight = MAX_WEIGHT - totalWeight;
                System.out.println("  Осталось мест: " + remainingPeople +
                        ", осталось по весу: " + remainingWeight + " кг");
            }
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("ИТОГОВАЯ ИНФОРМАЦИЯ");
        System.out.println("=".repeat(60));
        System.out.printf("%-30s: %d\n", "Количество людей в лифте", peopleCount);
        System.out.printf("%-30s: %d кг\n", "Общий вес", totalWeight);
        System.out.printf("%-30s: %s\n", "Причина остановки", stopReason);

        if (peopleCount > 0) {
            double averageWeight = (double) totalWeight / peopleCount;
            System.out.printf("%-30s: %.1f кг\n", "Средний вес человека", averageWeight);
        }

        if (peopleCount == MAX_PEOPLE) {
            System.out.println("✓ Лифт заполнен полностью по количеству людей");
        }
        if (Math.abs(totalWeight - MAX_WEIGHT) < 10) { // близко к максимуму
            System.out.println("⚠ Лифт близок к максимальной грузоподъемности");
        }

        System.out.println("=".repeat(60));

        scanner.close();
    }
}