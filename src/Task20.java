public class Task20 {
    public static void main(String[] args) {
        // Задание 20: наибольшее число в каждой строке матрицы 3x4
        int[][] matrix = {
            {4, 15, -2, 9},
            {7, 3, 12, 1},
            {-5, -8, -1, -6}
        };

        for (int i = 0; i < 3; i++) {
            int max = matrix[i][0]; // сначала считаем максимумом первый элемент строки
            for (int j = 1; j < 4; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
            System.out.println("Row " + (i + 1) + " max: " + max);
        }
    }
}
