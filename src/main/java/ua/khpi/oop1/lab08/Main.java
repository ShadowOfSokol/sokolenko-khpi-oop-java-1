package ua.khpi.oop1.lab08;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        System.out.println("Транспонування прямокутної матриці");
        runTransposeTest("Прямокутна 2x3", new int[][]{{4, 7, 1}, {2, 9, 3}});
        runTransposeTest("Квадратна 2x2", new int[][]{{1, 2}, {3, 4}});
        runTransposeTest("Один рядок 1x3", new int[][]{{5, 8, 2}});
        runTransposeTest("Один стовпець 3x1", new int[][]{{5}, {8}, {2}});
        runTransposeTest("Одна комірка 1x1", new int[][]{{9}});
        runTransposeTest("Порожня 0x0", new int[0][0]);
        runTransposeTest("Помилка (нерегулярна)", new int[][]{{1, 2}, {3}});
        runTransposeTest("Помилка (null)", null);

        System.out.println("\nЛокальні піки температурної карти");
        runPeaksTest("Кілька піків 3x3", new double[][]{
                {20.0, 25.0, 18.0},
                {19.0, 21.0, 30.0},
                {24.0, 17.0, 22.0}
        });
        runPeaksTest("Одна комірка 1x1", new double[][]{{36.6}});
        runPeaksTest("Один рядок 1x4", new double[][]{{10.0, 15.0, 15.0, 12.0}});
        runPeaksTest("Плато (рівні значення)", new double[][]{{20.0, 20.0}, {20.0, 20.0}});
        runPeaksTest("Порожня 0x0", new double[0][0]);
        runPeaksTest("Помилка (NaN у карті)", new double[][]{{20.0, Double.NaN}, {19.0, 21.0}});
        runPeaksTest("Помилка (нерегулярна)", new double[][]{{20.0, 25.0}, {19.0}});
    }

    // Перевірка прямокутності матриці
    static int getRectangularColumns(int[][] matrix) {
        if (matrix == null || (matrix.length > 0 && matrix[0] == null)) {
            return -1;
        }
        int cols = (matrix.length == 0) ? 0 : matrix[0].length;
        for (int r = 1; r < matrix.length; r++) {
            if (matrix[r] == null || matrix[r].length != cols) {
                return -1;
            }
        }
        return cols;
    }

    // Транспонування прямокутної матриці B[col][row] = A[row][col]
    static int[][] transposeMatrix(int[][] matrix, int cols) {
        if (matrix.length == 0 || cols == 0) {
            return new int[0][0];
        }
        int[][] result = new int[cols][matrix.length];
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < cols; c++) {
                result[c][r] = matrix[r][c];
            }
        }
        return result;
    }

    static void runTransposeTest(String label, int[][] input) {
        int cols = getRectangularColumns(input);
        if (cols < 0) {
            System.out.printf("[%s] Помилка: матриця null або не прямокутна%n", label);
            return;
        }
        System.out.printf("[%s] До: %s -> Після: %s%n",
                label, Arrays.deepToString(input), Arrays.deepToString(transposeMatrix(input, cols)));
    }

    // Перевірка прямокутності та скінченності температурної карти
    static boolean isValidMap(double[][] map) {
        if (map == null || (map.length > 0 && map[0] == null)) {
            return false;
        }
        int cols = (map.length == 0) ? 0 : map[0].length;
        for (double[] row : map) {
            if (row == null || row.length != cols) {
                return false;
            }
            for (double val : row) {
                if (!Double.isFinite(val)) {
                    return false;
                }
            }
        }
        return true;
    }

    // Побудова булевої карти локальних піків
    static boolean[][] findLocalPeaks(double[][] map) {
        if (map.length == 0 || map[0].length == 0) {
            return new boolean[0][0];
        }
        int rows = map.length;
        int cols = map[0].length;
        boolean[][] peaks = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                double cur = map[r][c];
                peaks[r][c] = (r == 0 || cur > map[r - 1][c])
                        && (r == rows - 1 || cur > map[r + 1][c])
                        && (c == 0 || cur > map[r][c - 1])
                        && (c == cols - 1 || cur > map[r][c + 1]);
            }
        }
        return peaks;
    }

    static void runPeaksTest(String label, double[][] map) {
        if (!isValidMap(map)) {
            System.out.printf("[%s] Помилка: некоректна форма або нечислові дані%n", label);
            return;
        }
        boolean[][] peaks = findLocalPeaks(map);
        int count = 0;
        for (boolean[] row : peaks) {
            for (boolean isPeak : row) {
                if (isPeak) {
                    count++;
                }
            }
        }
        System.out.printf("[%s] Піків: %d | Карта: %s%n", label, count, Arrays.deepToString(peaks));
    }
}
