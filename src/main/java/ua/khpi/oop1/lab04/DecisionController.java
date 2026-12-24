package ua.khpi.oop1.lab04;

public class DecisionController {

    public static void main(String[] args) {
        System.out.println("Заряд акумулятора");
        // Граничні, типові та некоректні дані для перевірки
        evaluateBattery(Double.NaN);
        evaluateBattery(Double.POSITIVE_INFINITY);
        evaluateBattery(-0.1);
        evaluateBattery(0.0);
        evaluateBattery(9.9);
        evaluateBattery(10.0);
        evaluateBattery(29.9);
        evaluateBattery(30.0);
        evaluateBattery(94.9);
        evaluateBattery(95.0);
        evaluateBattery(100.0);
        evaluateBattery(100.1);

        System.out.println("\n Голосування трьох датчиків");
        // Перестановки 20, 23, 21, граничні значення -50, 150
        voteSensors(20.0, 23.0, 21.0);
        voteSensors(23.0, 21.0, 20.0);
        voteSensors(21.0, 20.0, 23.0);
        voteSensors(-50.0, 150.0, 40.0);
        voteSensors(20.0, Double.NaN, 24.0);
        voteSensors(-50.1, 150.1, 25.0);
        voteSensors(Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY);
    }

    // Класифікація заряду акумулятора та вибір дії
      
    public static void evaluateBattery(double chargePercent) {
        boolean isFinite = Double.isFinite(chargePercent);
        boolean inRange = isFinite && (chargePercent >= 0.0 && chargePercent <= 100.0);

        String state;
        if (!inRange) {
            state = "invalid";
        } else if (chargePercent < 10.0) {
            state = "critical";
        } else if (chargePercent < 30.0) {
            state = "low";
        } else if (chargePercent < 95.0) {
            state = "normal";
        } else {
            state = "full";
        }

        String action = switch (state) {
            case "critical", "low" -> "charge";
            case "normal" -> "hold";
            case "full" -> "stop";
            default -> "reject";
        };

        System.out.printf("Вхід: %8.1f%% | В межах: %-5b | Стан: %-8s | Дія: %s%n",
                chargePercent, inRange, state, action);
    }

    // Перевірка трьох датчиків температури.

    public static void voteSensors(double t1, double t2, double t3) {
        boolean ok1 = Double.isFinite(t1) && (t1 >= -50.0 && t1 <= 150.0);
        boolean ok2 = Double.isFinite(t2) && (t2 >= -50.0 && t2 <= 150.0);
        boolean ok3 = Double.isFinite(t3) && (t3 >= -50.0 && t3 <= 150.0);

        int validCount = (ok1 ? 1 : 0) + (ok2 ? 1 : 0) + (ok3 ? 1 : 0);

        String status;
        double resultTemp;

        if (validCount == 3) {
            status = "voted";
            // Знаходження медіани трьох чисел без сортування 
            if ((t1 >= t2 && t1 <= t3) || (t1 <= t2 && t1 >= t3)) {
                resultTemp = t1;
            } else if ((t2 >= t1 && t2 <= t3) || (t2 <= t1 && t2 >= t3)) {
                resultTemp = t2;
            } else {
                resultTemp = t3;
            }
        } else if (validCount == 2) {
            status = "degraded";
            if (!ok1) {
                resultTemp = (t2 + t3) / 2.0;
            } else if (!ok2) {
                resultTemp = (t1 + t3) / 2.0;
            } else {
                resultTemp = (t1 + t2) / 2.0;
            }
        } else {
            status = "failed";
            resultTemp = Double.NaN;
        }

        System.out.printf("Покази: (%6.1f, %6.1f, %6.1f) | Коректних: %d | Статус: %-8s | Температура: %.2f °C%n",
                t1, t2, t3, validCount, status, resultTemp);
    }
}
