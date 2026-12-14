package ua.khpi.oop1.lab02;

public class MeasurementConverter {

    public static void main(String[] args) {
        final long BYTES_PER_KIB = 1024L;
        final long BYTES_PER_MIB = BYTES_PER_KIB * 1024L;
        final long BYTES_PER_GIB = BYTES_PER_MIB * 1024L;

        // Типовий випадок
        long typicalBytes = 2_500_000_000L;
        long typKibInt = typicalBytes / BYTES_PER_KIB;
        long typMibInt = typicalBytes / BYTES_PER_MIB;
        long typGibInt = typicalBytes / BYTES_PER_GIB;
        double typKibExact = typicalBytes / 1024.0;
        double typMibExact = typKibExact / 1024.0;
        double typGibExact = typMibExact / 1024.0;

        System.out.println("--- Типовий набір ---");
        System.out.printf("Байти: %d B%n", typicalBytes);
        System.out.printf("KiB: ціле = %d, точне = %.6f (різниця = %.6f)%n", typKibInt, typKibExact, typKibExact - typKibInt);
        System.out.printf("MiB: ціле = %d, точне = %.6f (різниця = %.6f)%n", typMibInt, typMibExact, typMibExact - typMibInt);
        System.out.printf("GiB: ціле = %d, точне = %.6f (різниця = %.6f)%n%n", typGibInt, typGibExact, typGibExact - typGibInt);

        // Мінімум (0 байтів)
        long minBytes = 0L;
        long minKibInt = minBytes / BYTES_PER_KIB;
        long minMibInt = minBytes / BYTES_PER_MIB;
        long minGibInt = minBytes / BYTES_PER_GIB;
        double minKibExact = minBytes / 1024.0;
        double minMibExact = minKibExact / 1024.0;
        double minGibExact = minMibExact / 1024.0;

        System.out.println("--- Мінімальний набір ---");
        System.out.printf("Байти: %d B%n", minBytes);
        System.out.printf("KiB: ціле = %d, точне = %.6f (різниця = %.6f)%n", minKibInt, minKibExact, minKibExact - minKibInt);
        System.out.printf("MiB: ціле = %d, точне = %.6f (різниця = %.6f)%n", minMibInt, minMibExact, minMibExact - minMibInt);
        System.out.printf("GiB: ціле = %d, точне = %.6f (різниця = %.6f)%n%n", minGibInt, minGibExact, minGibExact - minGibInt);

        // Максимум (1 TiB)
        long maxBytes = 1_099_511_627_776L;
        long maxKibInt = maxBytes / BYTES_PER_KIB;
        long maxMibInt = maxBytes / BYTES_PER_MIB;
        long maxGibInt = maxBytes / BYTES_PER_GIB;
        double maxKibExact = maxBytes / 1024.0;
        double maxMibExact = maxKibExact / 1024.0;
        double maxGibExact = maxMibExact / 1024.0;

        System.out.println("--- Максимальний набір ---");
        System.out.printf("Байти: %d B%n", maxBytes);
        System.out.printf("KiB: ціле = %d, точне = %.6f (різниця = %.6f)%n", maxKibInt, maxKibExact, maxKibExact - maxKibInt);
        System.out.printf("MiB: ціле = %d, точне = %.6f (різниця = %.6f)%n", maxMibInt, maxMibExact, maxMibExact - maxMibInt);
        System.out.printf("GiB: ціле = %d, точне = %.6f (різниця = %.6f)%n%n", maxGibInt, maxGibExact, maxGibExact - maxGibInt);

        // Ризиковий набір (межа int)
        long riskyBytes = 2_147_483_647L;
        long riskyKibInt = riskyBytes / BYTES_PER_KIB;
        long riskyMibInt = riskyBytes / BYTES_PER_MIB;
        long riskyGibInt = riskyBytes / BYTES_PER_GIB;
        double riskyKibExact = riskyBytes / 1024.0;
        double riskyMibExact = riskyKibExact / 1024.0;
        double riskyGibExact = riskyMibExact / 1024.0;

        System.out.println("--- Ризиковий набір ---");
        System.out.printf("Байти: %d B%n", riskyBytes);
        System.out.printf("KiB: ціле = %d, точне = %.6f (різниця = %.6f)%n", riskyKibInt, riskyKibExact, riskyKibExact - riskyKibInt);
        System.out.printf("MiB: ціле = %d, точне = %.6f (різниця = %.6f)%n", riskyMibInt, riskyMibExact, riskyMibExact - riskyMibInt);
        System.out.printf("GiB: ціле = %d, точне = %.6f (різниця = %.6f)%n%n", riskyGibInt, riskyGibExact, riskyGibExact - riskyGibInt);

        // Поглиблений рівень (завдання A)
        System.out.println("--- Поглиблений рівень: розкладання часу ---");
        decomposeAndVerify(0L);
        decomposeAndVerify(999_999L);
        decomposeAndVerify(60_000_000L);
        decomposeAndVerify(90_061_000_001L);
        decomposeAndVerify(Long.MAX_VALUE);
    }

    public static void decomposeAndVerify(long totalMicros) {
        final long MICROS_PER_SECOND = 1_000_000L;
        final long MICROS_PER_MINUTE = 60L * MICROS_PER_SECOND;
        final long MICROS_PER_HOUR = 60L * MICROS_PER_MINUTE;
        final long MICROS_PER_DAY = 24L * MICROS_PER_HOUR;

        long days = totalMicros / MICROS_PER_DAY;
        long remAfterDays = totalMicros % MICROS_PER_DAY;

        int hours = (int) (remAfterDays / MICROS_PER_HOUR);
        long remAfterHours = remAfterDays % MICROS_PER_HOUR;

        int minutes = (int) (remAfterHours / MICROS_PER_MINUTE);
        long remAfterMinutes = remAfterHours % MICROS_PER_MINUTE;

        int seconds = (int) (remAfterMinutes / MICROS_PER_SECOND);
        int microseconds = (int) (remAfterMinutes % MICROS_PER_SECOND);

        // Збираємо назад для перевірки
        long restoredMicros = days * MICROS_PER_DAY
                + hours * MICROS_PER_HOUR
                + minutes * MICROS_PER_MINUTE
                + seconds * MICROS_PER_SECOND
                + microseconds;

        boolean isExact = (totalMicros == restoredMicros);

        System.out.printf("Вхід: %d мкс%n", totalMicros);
        System.out.printf("Залишки: після діб = %d мкс, після год = %d мкс, після хв = %d мкс%n",
                remAfterDays, remAfterHours, remAfterMinutes);
        System.out.printf("Результат: %d д, %d год, %d хв, %d с, %d мкс%n",
                days, hours, minutes, seconds, microseconds);
        System.out.printf("Зворотна перевірка: %d мкс (збіг = %b)%n%n", restoredMicros, isExact);
    }
}
