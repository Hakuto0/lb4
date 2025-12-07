package laba4;

public class Ex3 {
    static void main(String[] args) {
        int weight = 10;
        int height = 6;
        int[][] rectangle = new int[height][weight];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < weight; j++) {
                rectangle[i][j] = 2;
            }
        }
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < weight; j++) {
                System.out.print(rectangle[i][j] + " ");
            }
            System.out.println();
        }
    }
}
