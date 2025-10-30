package Datos;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Quizpersonregistration {

    public static String readNonEmpty(Scanner sc, String prompt) {
        String value;
        do {
            System.out.print(prompt);
            value = sc.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("The field cannot be empty. Please try again.");
            }
        } while (value.isEmpty());
        return value;
    }

    public static int readPositiveInteger(Scanner sc, String prompt) {
        int number = -1;
        boolean valid = false;
        do {
            System.out.print(prompt);
            try {
                number = Integer.parseInt(sc.nextLine());
                if (number > 0) {
                    valid = true;
                } else {
                    System.out.println("The number must be positive.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        } while (!valid);
        return number;
    }

    public static String readValidEmail(Scanner sc, String prompt) {
        String email;
        do {
            System.out.print(prompt);
            email = sc.nextLine().trim();
            if (!email.contains("@")) {
                System.out.println("The email address must contain '@'.");
            }
        } while (!email.contains("@"));
        return email;
    }

    public static String readValidPhone(Scanner sc, String prompt) {
        String phone;
        do {
            System.out.print(prompt);
            phone = sc.nextLine().trim();
            if (!phone.matches("\\d{8,}")) {
                System.out.println("The phone number must contain only digits and be at least 8 characters long.");
            }
        } while (!phone.matches("\\d{8,}"));
        return phone;
    }

    public static void saveLine(String line) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("personas.txt", true))) {
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
