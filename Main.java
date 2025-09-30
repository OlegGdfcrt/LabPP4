import java.util.Scanner;

class LabPP4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите зашифрованный текст: ");
        String encryptedText = scanner.nextLine();

        String decryptedText = decode(encryptedText);

        System.out.println("Расшифрованный текст: " + decryptedText);

        scanner.close();
    }

    public static String decode(String encryptedText) {
        if (encryptedText == null || encryptedText.isEmpty()) {
            return encryptedText;
        }

        int length = encryptedText.length();
        char[] result = new char[length];

        int groupSize = (length + 2) / 3;
        int index = 0;

        for (int i = 0; i < groupSize; i++) {
            if (i < length) {
                result[i] = encryptedText.charAt(index++);
            }

            if (i + groupSize < length) {
                result[i + groupSize] = encryptedText.charAt(index++);
            }

            if (i + 2 * groupSize < length) {
                result[i + 2 * groupSize] = encryptedText.charAt(index++);
            }
        }

        return new String(result);
    }
}