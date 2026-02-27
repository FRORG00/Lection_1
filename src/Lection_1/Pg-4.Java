import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] array2 = {2, 4, 6, 8, 10, 12, 14};

        System.out.println("Первый массив: " + Arrays.toString(array1));
        System.out.println("Второй массив: " + Arrays.toString(array2));

        int[] result = findDifference(array1, array2);

        System.out.println("Элементы, которые есть в первом массиве, но нет во втором: " +
                Arrays.toString(result));
        System.out.println("Количество таких элементов: " + result.length);
    }

    public static int[] findDifference(int[] first, int[] second) {
        int[] temp = new int[first.length];
        int count = 0;

        for (int i = 0; i < first.length; i++) {
            boolean found = false;
            int currentElement = first[i];

            for (int j = 0; j < second.length; j++) {
                if (currentElement == second[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                temp[count] = currentElement;
                count++;
            }
        }

        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = temp[i];
        }

        return result;
    }
}