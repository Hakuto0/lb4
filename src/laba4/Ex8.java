package laba4;

import java.util.Scanner;

public class Ex8 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите текст для шифрования: ");
        String original = in.nextLine();

        System.out.println("Введите ключ: ");
        int key = in.nextInt();
        in.nextLine();

        String encryptedText = encrypt(original, key);
        System.out.println("Текст после преобразования: " + encryptedText);

        while (true) {
            System.out.println("Выполнить обратное преобразование? (y/n) ");
            String choice = in.nextLine().trim().toLowerCase();

            if(choice.equals("y")) {
                String decryptedText = decrypt(encryptedText, key);
                System.out.println("Текст обратного преобразования: " + decryptedText);
                break;
            } else if (choice.equals("n")) {
                System.out.println("До свидания!");
                break;
            } else {
                System.out.println("Введите корректный ответ (y или n)");
            }
        }
        in.close();
    }

    public static String encrypt(String text, int key) {
        StringBuilder result = new StringBuilder();
        for (char character : text.toCharArray()) {
            char shiftedChar = (char) (character + key);
            result.append(shiftedChar);
        }
        return result.toString();
    }
    public static String decrypt(String text, int key) {
        return encrypt(text, -key);
    }
}
