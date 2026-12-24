package ua.khpi.oop1.lab05;

public class Main {

    public static void main(String[] args) {
        System.out.println("Сума квадратів і кубів");
        // Типові, граничні та некоректні значення (n=0, n=100, q=0, q=1_000_000)
        runPowersTask(5, 30);          // Типовий
        runPowersTask(5, 29);          // Пороговий
        runPowersTask(10, 500);        // Відсутність збігу
        runPowersTask(0, 0);           // Порожній діапазон 
        runPowersTask(100, 1_000_000); // Верхня межа
        runPowersTask(-1, 10);            // Некоректне n < 0
        runPowersTask(10, 1_000_001);  // Некоректний поріг q > 1 000 000
        System.out.println("\n Цілий квадратний корінь");
        // Задані перевірки (27, 49, 0), власний граничний набір (10000, 9999) та некоректні (-1, 10001)
        runSqrtTask(27);
        runSqrtTask(49);
        runSqrtTask(0);
        runSqrtTask(9999);
        runSqrtTask(10_000);
        runSqrtTask(-5);
        runSqrtTask(10_001);
    }

    // Обчислення суми квадратів чисел від 1 до n.
    
    public static long computeSumOfSquares(int n) {
        long sumSquares = 0L;
        for (int i = 1; i <= n; i++) {
            sumSquares += (long) i * i;
        }
        return sumSquares;
    }

    // Обчислення суми кубів чисел від 1 до n.
    public static long computeSumOfCubes(int n) {
        long sumCubes = 0L;
        for (int i = 1; i <= n; i++) {
            sumCubes += (long) i * i * i;
        }
        return sumCubes;
    }

    // Пошук найменшого k in [1, n], для якого сума квадратів строго більша за q.

    public static int findThresholdIndex(int n, int q) {
        long currentSum = 0L;
        for (int k = 1; k <= n; k++) {
            currentSum += (long) k * k;
            if (currentSum > q) {
                return k;
            }
        }
        return -1;
    }

    public static void runPowersTask(int n, int q) {
        boolean isValid = (n >= 0 && n <= 100) && (q >= 0 && q <= 1_000_000);
        if (!isValid) {
            System.out.printf("Вхід (n=%4d, q=%7d) | Помилка: параметри поза допустимими межами%n", n, q);
            return;
        }

        long sumSquares = computeSumOfSquares(n);
        long sumCubes = computeSumOfCubes(n);
        int minK = findThresholdIndex(n, q);

        String thresholdInfo = (minK != -1) ? ("k = " + minK) : "відсутнє";
        System.out.printf("Вхід (n=%3d, q=%7d) | Сума квадратів: %6d | Сума кубів: %8d | Перше k (сума > q): %s%n",
                n, q, sumSquares, sumCubes, thresholdInfo);
    }

    // Цілий квадратний корінь через послідовне віднімання непарних чисел

    public static int computeIntSqrtRoot(int n) {
        int remainder = n;
        int odd = 1;
        int count = 0;

        while (remainder >= odd) {
            remainder -= odd;
            odd += 2;
            count++;
        }
        return count;
    }

    public static int computeIntSqrtRemainder(int n) {
        int remainder = n;
        int odd = 1;

        while (remainder >= odd) {
            remainder -= odd;
            odd += 2;
        }
        return remainder;
    }

    public static void runSqrtTask(int n) {
        if (n < 0 || n > 10_000) {
            System.out.printf("Вхід n = %6d | Помилка: n має належати [0, 10000]%n", n);
            return;
        }

        int root = computeIntSqrtRoot(n);
        int remainder = computeIntSqrtRemainder(n);

        System.out.printf("Вхід n = %5d | Корінь (root): %3d | Залишок (remainder): %3d%n",
                n, root, remainder);
    }
}
