package laba4;
import java.util.Random;

public class Ex6 {
    static void main(String[] args) {
        Random random = new Random();

        final int ORIGINAL_ROWS = 4;
        final int ORIGINAL_COLS = 5;

        int[][] originalMassive = new int[ORIGINAL_ROWS][ORIGINAL_COLS];

        for(int i = 0; i < ORIGINAL_ROWS; i++) {
            for(int j = 0; j < ORIGINAL_COLS; j++) {
                originalMassive[i][j] = random.nextInt(90) + 10;
            }
        }
        for(int i = 0; i < ORIGINAL_ROWS; i++) {
            for(int j = 0; j < ORIGINAL_COLS; j++) {
                System.out.print(" " + originalMassive[i][j]);
            }
            System.out.println();
        }
        int rowRemove = random.nextInt(ORIGINAL_ROWS);
        int colRemove = random.nextInt(ORIGINAL_COLS);

        System.out.println("Будут удалены строка с индексом " + rowRemove + " и столб с индексом " + colRemove);

        int newRows = ORIGINAL_ROWS - 1;
        int newCols = ORIGINAL_COLS - 1;
        int[][] newMassive = new int[newRows][newCols];

        int p = 0;
        for(int i = 0; i < ORIGINAL_ROWS; i++) {
            if(i == rowRemove) {
                continue;
            }
            int q = 0;
            for(int j = 0; j < ORIGINAL_COLS; j++) {
                if(j == colRemove) {
                    continue;
                }
                newMassive[p][q] = originalMassive[i][j];
                q++;
            }
            p++;
        }
        for(int i = 0; i < newRows; i++) {
            for(int j = 0; j < newCols; j++) {
                System.out.print(" " + newMassive[i][j]);
            }
            System.out.println();
        }

    }
}
