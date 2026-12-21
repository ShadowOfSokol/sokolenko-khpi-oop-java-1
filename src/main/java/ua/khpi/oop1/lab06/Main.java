package ua.khpi.oop1.lab06;

public class Main {

    public static void main(String[] args) {
        System.out.println("Потужність та енергія");
        runElectricalTest(12.0, 2.5, 10.0);      // Типовий
        runElectricalTest(230.0, 0.0, 60.0);     // Нульовий струм
        runElectricalTest(5.0, 1.2, 0.0);        // Нульова тривалість
        runElectricalTest(12.0, 2.5, -5.0);                       // Від'ємна тривалість
        runElectricalTest(Double.NaN, 2.0, 5.0);               // Нечислове значення NaN

        System.out.println("Синхронізація подій");
        runSyncTest(20L, 30L);                   // Задана пара: НСД = 10, НСК = 60
        runSyncTest(17L, 19L);                   // Взаємно прості: НСД = 1, НСК = 323
        runSyncTest(250L, 1000L);                // Кратні періоди: НСД = 250, НСК = 1000
        runSyncTest(15L, 15L);                   // Однакові періоди: НСД = 15, НСК = 15
        runSyncTest(1L, Long.MAX_VALUE);                   // Власний граничний: НСК = Long.MAX_VALUE
        runSyncTest(Long.MAX_VALUE, Long.MAX_VALUE - 1L);             // Вихід НСК за межі long
        runSyncTest(0L, 30L);                    // Недопустимий нульовий період
        runSyncTest(-10L, 20L);                             // Недопустимий від'ємний період
    }

    // Обчислення потужності та енергії та середньої потужності за напругою струмом та тривалістю

    static boolean isValidElectricalInput(double voltageVolts, double currentAmps, double durationSeconds) {
        return Double.isFinite(voltageVolts)
                && Double.isFinite(currentAmps)
                && Double.isFinite(durationSeconds)
                && durationSeconds >= 0.0;
    }

    static double powerWatts(double voltageVolts, double currentAmps) {
        return voltageVolts * currentAmps;
    }

    static double energyJoules(double powerWatts, double durationSeconds) {
        return powerWatts * durationSeconds;
    }

    static double averagePowerWatts(double energyJoules, double durationSeconds, double instantPowerWatts) {
        return (durationSeconds > 0.0) ? (energyJoules / durationSeconds) : instantPowerWatts;
    }

    static void runElectricalTest(double voltageVolts, double currentAmps, double durationSeconds) {
        if (!isValidElectricalInput(voltageVolts, currentAmps, durationSeconds)) {
            System.out.printf("Вхід (U=%6.1f В, I=%5.2f А, t=%5.1f с) | Помилка: некоректні дані%n",
                    voltageVolts, currentAmps, durationSeconds);
            return;
        }

        double pWatts = powerWatts(voltageVolts, currentAmps);
        double eJoules = energyJoules(pWatts, durationSeconds);
        double avgPWatts = averagePowerWatts(eJoules, durationSeconds, pWatts);

        System.out.printf("Вхід (U=%6.1f В, I=%5.2f А, t=%5.1f с) | P = %7.2f Вт | E = %8.2f Дж | P_сер = %7.2f Вт%n",
                voltageVolts, currentAmps, durationSeconds, pWatts, eJoules, avgPWatts);
    }

    // Синхронізація подій

    static boolean arePositivePeriods(long periodAMs, long periodBMs) {
        return periodAMs > 0L && periodBMs > 0L;
    }

    static long gcd(long a, long b) {
        while (b != 0L) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    static long lcm(long a, long b) {
        long divisor = gcd(a, b);
        long reducedA = a / divisor;
        if (reducedA > Long.MAX_VALUE / b) {
            return -1L; // Переповнення діапазону long
        }
        return reducedA * b;
    }

    static void runSyncTest(long periodAMs, long periodBMs) {
        if (!arePositivePeriods(periodAMs, periodBMs)) {
            System.out.printf("Періоди (%d мс, %d мс) | Помилка: періоди мають бути > 0%n",
                    periodAMs, periodBMs);
            return;
        }

        long divisor = gcd(periodAMs, periodBMs);
        long syncPeriodMs = lcm(periodAMs, periodBMs);

        if (syncPeriodMs == -1L) {
            System.out.printf("Періоди (%d мс, %d мс) | НСД: %d мс | Помилка: вихід НСК за межі long%n",
                    periodAMs, periodBMs, divisor);
        } else {
            System.out.printf("Періоди (%d мс, %d мс) | НСД: %d мс | НСК: %d мс%n",
                    periodAMs, periodBMs, divisor, syncPeriodMs);
        }
    }
}
