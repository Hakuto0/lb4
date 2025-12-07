package laba4;

public class Ex4 {
    static void main(String[] args) {
        int height = 10;
        int weight = 10;
        char[][] triangle = new char[height][weight];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < weight; j++) {
                if (j <= i) {
                    triangle[i][j] = '*';
                } else {
                    triangle[i][j] = ' ';
                }
            }
        }
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < weight; j++) {
                System.out.print(triangle[i][j] + " ");
            }
            System.out.println();
        }
    }
}