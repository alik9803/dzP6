import java.util.Scanner;

class Summary {
    static boolean IsInRange(double value, double min, double max) {
        return value >= min && value <= max;
    }

    static double Average(double[] values) {
        double sum = 0;
        for (int i = 0; i < values.length; i++) {
//            sum += values[i];
        }
        return sum / values.length;
    }

    static int CountOutOfRange(double[] values, double min, double max) {
        int count = 0;
        for (int i = 0; i < values.length; i++) {
            if (!IsInRange(values[i], min, max)) {
                count++;
//            }
        }
        return count;
    }

    static void PrintSummary(int length, double min, double max,
                             double average, boolean averageDefined, int outCount) {
        System.out.println("Показаний: " + length);
        System.out.println("Диапазон нормы: [" + min + "; " + max + "]");
        if (averageDefined) {
            System.out.println("Среднее: " + average);
        } else {
            System.out.println("Среднее не определено: массив пуст");
        }
        System.out.println("Вне диапазона: " + outCount);
    }

    static void Demo(int n) {
        n = n + 1;
        System.out.println("Внутри Demo n = " + n);
    }

    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите границы диапазона low и high: ");
        double low = in.nextDouble();
        double high = in.nextDouble();

        System.out.print("Введите показания через пробел (можно пусто): ");
        String line = in.nextLine();
        if (line.trim().isEmpty()) {
            line = in.nextLine();
        }

        line = line.trim();
        String[] parts;
        if (line.isEmpty()) {
            parts = new String[0];
        } else {
            parts = line.split("\\s+");
        }

        double[] values = new double[parts.length];
        for (int i = 0; i < parts.length; i++) {
            values[i] = Double.parseDouble(parts[i]);
        }

        boolean averageDefined = values.length > 0;
        double average = 0;
        if (averageDefined) {
            average = Average(values);
        }

        int outCount = CountOutOfRange(values, low, high);
        PrintSummary(values.length, low, high, average, averageDefined, outCount);
        int x = 10;
        Demo(x);
        System.out.println("После Demo x = " + x);
    }
}
