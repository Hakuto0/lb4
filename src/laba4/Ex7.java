package laba4;

public class Ex7 {
    static void main(String[] args) {
        int size = 8;
        int[][] massive = new int[size][size];

        int currentValue = 10;

        for (int i = 0; i < size; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < size; j++) {
                    massive[i][j] = currentValue++;
                }
            } else {
                for(int j = size - 1; j >= 0; j--) {
                    massive[i][j] = currentValue++;
                }
            }
        }
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(" " + massive[i][j]);
            }
            System.out.println();
        }
    }
}
