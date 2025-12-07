package laba4;

public class Ex2 {
    static void main(String[] args) {
        int height = 10;
        char symbol = '*';

        for (int i = 1 ; i < height; i ++) {
            for (int j = 0 ; j < i; j++) {
                System.out.print(symbol);
            }
            System.out.println();
        }
    }
}