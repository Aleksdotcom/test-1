import java.util.OptionalInt;
import java.util.stream.IntStream;

public class MinDiagonal {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 8, 2, 2, 13},
                {6, 7, 33, 1, 12},
                {3, 2, 24, 5, -2},
                {75, 68, 9, 5, 0},
                {2, 88, 55, -5, 56}
        };

        int[][] matrix_1 = {
                {7, 8, 2, 2},
                {6, 7, 33, 1},
                {3, 2, 24, 5},
                {75, 68, 9, 5},
        };

        int[][] matrix_2 = {
                {1},
        };

        solution(matrix);
        solution(matrix_1);
        solution(matrix_2);

    }

    public static void solution(int[][] matrix) {
        int n = matrix.length;
        int center = n / 2;

        // Функция для обработки результата
        java.util.function.Consumer<OptionalInt> printMin = opt -> {
            if (opt.isPresent()) {
                System.out.println("Минимум: " + opt.getAsInt());
            } else {
                System.out.println("Нет элементов для анализа");
            }
        };

        // Главная диагональ
        OptionalInt minMain = IntStream.range(0, n)
                .filter(i -> !(n % 2 == 1 && i == center))
                .map(i -> matrix[i][i])
                .min();

        System.out.print("Главная диагональ: ");
        printMin.accept(minMain);

        // Побочная диагональ
        OptionalInt minSecondary = IntStream.range(0, n)
                .filter(i -> !(n % 2 == 1 && i == center))
                .map(i -> matrix[i][n - 1 - i])
                .min();

        System.out.print("Побочная диагональ: ");
        printMin.accept(minSecondary);
    }
}