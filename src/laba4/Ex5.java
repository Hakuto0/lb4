package laba4;

import java.util.Random;
import java.util.Arrays;

public class Ex5  {
    static void main(String[] args) {
        Random random = new Random();
        int rows = 3;
        int cols = 5;

        int[][] massive = new int[rows][cols];
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                massive[i][j] = random.nextInt(90) + 10;
            }
        }
        System.out.println("Исходный массив: ");
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                System.out.print(" " + massive[i][j]);
            }
            System.out.println();
        }
        int anotherRows = cols;
        int anotherCoal = rows;
        int[][] anotherMassive = new int[anotherRows][anotherCoal];

        for(int i = 0; i < anotherCoal; i++) {
            for(int j = 0; j < anotherRows; j++) {
                anotherMassive[j][i] = massive[i][j];
            }
        }
        System.out.println("Переделанный массив массив: ");
        for(int i = 0; i < anotherRows; i++) {
            for(int j = 0; j < anotherCoal; j++) {
                System.out.print(" " + anotherMassive[i][j]);
            }
            System.out.println();
        }
    }
}
