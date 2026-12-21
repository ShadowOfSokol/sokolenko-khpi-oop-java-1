package ua.khpi.oop1.lab07;

import java.util.Arrays;

public class Main {

    // Спеціальне значення для позначення пропущеного вимірювання
    static final int MISSING = Integer.MIN_VALUE;

    public static void main(String[] args) {
        System.out.println("Сортування вставками");
        runSortTest("Типовий", new int[]{7, 3, 8, 2, 5}, true);
        runSortTest("Порожній", new int[]{}, false);
        runSortTest("Один елемент", new int[]{42}, false);
        runSortTest("Повтори", new int[]{4, 2, 4, 1, 2}, false);
        runSortTest("Уже впорядкований", new int[]{1, 2, 3, 4, 5}, false);
        runSortTest("Зворотний", new int[]{5, 4, 3, 2, 1}, false);
        runSortTest("Помилка (null)", null, false);

        System.out.println("Ущільнення масиву");
        runCompactTest("Заданий приклад", new int[]{12, MISSING, 8, MISSING, 8});
        runCompactTest("Порожній", new int[]{});
        runCompactTest("Без пропусків", new int[]{10, 20, 30});
        runCompactTest("Лише пропуски", new int[]{MISSING, MISSING, MISSING});
        runCompactTest("Сусідні пропуски", new int[]{MISSING, 5, MISSING, MISSING, 9, MISSING});
        runCompactTest("Один елемент", new int[]{77});
        runCompactTest("Помилка (null)", null);
    }

    // Сортування масиву за зростанням методом вставок із підрахунком зсувів
    static int insertionSortWithShifts(int[] values, boolean printSteps) {
        int shifts = 0;
        for (int index = 1; index < values.length; index++) {
            int key = values[index];
            int pos = index - 1;

            // Зсув елементів, більших за поточний key, праворуч
            while (pos >= 0 && values[pos] > key) {
                values[pos + 1] = values[pos];
                pos--;
                shifts++;
            }
            values[pos + 1] = key;
            if (printSteps) {
                System.out.printf("  Крок %d: %s (зсувів: %d)%n", index, Arrays.toString(values), shifts);
            }
        }
        return shifts;
    }

    // Запуск тесту сортування на незалежній копії вхідного масиву
    static void runSortTest(String label, int[] input, boolean printSteps) {
        if (input == null) {
            System.out.printf("[%s] Помилка: вхідний масив null%n", label);
            return;
        }
        int[] copy = Arrays.copyOf(input, input.length);
        int shifts = insertionSortWithShifts(copy, printSteps);
        System.out.printf("[%s] До: %s -> Після: %s | Зсувів: %d%n",
                label, Arrays.toString(input), Arrays.toString(copy), shifts);
    }

    // Стабільне ущільнення масиву з поверненням нового логічного розміру
    static int compactMeasurements(int[] samples) {
        int writeIndex = 0;

        // Перенесення коректних показів на початок масиву
        for (int readIndex = 0; readIndex < samples.length; readIndex++) {
            if (samples[readIndex] != MISSING) {
                samples[writeIndex++] = samples[readIndex];
            }
        }

        // Заповнення залишкового хвоста 
        for (int i = writeIndex; i < samples.length; i++) {
            samples[i] = MISSING;
        }
        return writeIndex;
    }

    // Запуск тесту ущільнення на копії масиву
    static void runCompactTest(String label, int[] input) {
        if (input == null) {
            System.out.printf("[%s] Помилка: вхідний масив null%n", label);
            return;
        }
        int[] copy = Arrays.copyOf(input, input.length);
        int validSize = compactMeasurements(copy);
        int[] validPart = Arrays.copyOf(copy, validSize);

        System.out.printf("[%s] До: %s -> Розмір: %d, Валідні: %s%n",
                label,
                Arrays.toString(input).replace(String.valueOf(MISSING), "MIN"),
                validSize,
                Arrays.toString(validPart));
    }
}
