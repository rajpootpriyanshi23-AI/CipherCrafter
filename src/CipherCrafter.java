import java.util.Random;
import java.util.Scanner;

public class CipherCrafter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String upperCase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowerCase = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String specialChars = "!@#$%^&*()-_=+[]{}<>?/";

        String characterPool = "";

        System.out.println("===== RANDOM PASSWORD GENERATOR =====");

        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        System.out.print("Include Uppercase Letters? (yes/no): ");
        String upper = sc.next();

        System.out.print("Include Lowercase Letters? (yes/no): ");
        String lower = sc.next();

        System.out.print("Include Numbers? (yes/no): ");
        String number = sc.next();

        System.out.print("Include Special Characters? (yes/no): ");
        String special = sc.next();

        if (upper.equalsIgnoreCase("yes")) {
            characterPool += upperCase;
        }

        if (lower.equalsIgnoreCase("yes")) {
            characterPool += lowerCase;
        }

        if (number.equalsIgnoreCase("yes")) {
            characterPool += numbers;
        }

        if (special.equalsIgnoreCase("yes")) {
            characterPool += specialChars;
        }

        if (characterPool.isEmpty()) {
            System.out.println("Error: Select at least one character type!");
            return;
        }

        Random random = new Random();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characterPool.length());
            password.append(characterPool.charAt(index));
        }

        System.out.println("\nGenerated Password: " + password);

        sc.close();
    }
}