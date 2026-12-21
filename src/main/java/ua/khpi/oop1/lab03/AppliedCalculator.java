package ua.khpi.oop1.lab03;

public class AppliedCalculator {

    public static void main(String[] args) {

        // Вхідні дані 
        double R1_Ohm = 10.0;
        double R2_Ohm = 15.0;
        double U_V = 12.0;

        // Проміжні та підсумкові обчислення
        double R_seq_Ohm = R1_Ohm + R2_Ohm;
        double R_prod_Ohm2 = R1_Ohm * R2_Ohm;
        double R_par_Ohm = (R_seq_Ohm != 0.0) ? (R_prod_Ohm2 / R_seq_Ohm) : 0.0;

        double I_seq_A = (R_seq_Ohm != 0.0) ? (U_V / R_seq_Ohm) : 0.0;
        double I_par_A = (R_par_Ohm != 0.0) ? (U_V / R_par_Ohm) : 0.0;

        // Незалежна контрольна властивість 
        double I1_A = (R1_Ohm != 0.0) ? (U_V / R1_Ohm) : 0.0;
        double I2_A = (R2_Ohm != 0.0) ? (U_V / R2_Ohm) : 0.0;
        double I_sum_A = I1_A + I2_A;
        double eps_A = 1e-9;
        boolean isCircuitValid = Math.abs(I_par_A - I_sum_A) <= eps_A;

        // Виведення трасування та результатів
        System.out.printf("Вхід: R1 = %.3f Ом, R2 = %.3f Ом, U = %.3f В%n", R1_Ohm, R2_Ohm, U_V);
        System.out.printf("Послідовний опір (R_seq): %.3f Ом%n", R_seq_Ohm);
        System.out.printf("Добуток опорів (R1 * R2): %.3f Ом^2%n", R_prod_Ohm2);
        System.out.printf("Паралельний опір (R_par): %.3f Ом%n", R_par_Ohm);
        System.out.printf("Струм при послідовному з'єднанні (I_seq): %.4f А%n", I_seq_A);
        System.out.printf("Струм при паралельному з'єднанні (I_par): %.4f А%n", I_par_A);
        System.out.printf("Контроль (I1 + I2 = %.4f А): %b%n%n", I_sum_A, isCircuitValid);

        // Кільцевий енкодер
        testEncoder(100, 140);
        testEncoder(4090, 6);
        testEncoder(6, 4090);
        testEncoder(512, 512);
        testEncoder(0, 4095); // Власний граничний набір
        testEncoder(-1, 100); // Перевірка некоректних даних
    }

    public static void testEncoder(int fromPos, int toPos) {
        final int MAX_POS = 4096;

        // Перевірка обмежень
        boolean isValid = (fromPos >= 0 && fromPos < MAX_POS) && (toPos >= 0 && toPos < MAX_POS);

        // Обчислення кроків за та проти годинникової стрілки
        int cwSteps = isValid ? (((toPos - fromPos) + MAX_POS) % MAX_POS) : -1;
        int ccwSteps = isValid ? (((fromPos - toPos) + MAX_POS) % MAX_POS) : -1;

        // Зворотна перевірка відновлення позиції
        int checkFromCw = isValid ? ((fromPos + cwSteps) % MAX_POS) : -1;
        int checkFromCcw = isValid ? (((fromPos - ccwSteps) + MAX_POS) % MAX_POS) : -1;

        boolean okCw = isValid && (checkFromCw == toPos);
        boolean okCcw = isValid && (checkFromCcw == toPos);

        System.out.printf("Вхід (%4d -> %4d) | Валідність: %-5b | CW: %4d, CCW: %4d | Перевірка: %b%n",
                fromPos, toPos, isValid, cwSteps, ccwSteps, (okCw && okCcw));
    }
}
