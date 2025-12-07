package laba4;

public class Ex1 {
    static void main(String[] args) {
        int height = 11;
        int weight = 23;
        char symbol = '*';

        for (int i = 0 ; i < height; i++) {
            for (int j = 0 ; j < weight; j++) {
                System.out.print(symbol);
            }
            System.out.println();
        }
    }
}
