package Datos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String fullName = Quizpersonregistration.readNonEmpty(sc, "Enter full name: ");
        String id = Quizpersonregistration.readNonEmpty(sc, "Enter ID (ID card or identification number): ");
        int age = Quizpersonregistration.readPositiveInteger(sc, "Enter age: ");
        String email = Quizpersonregistration.readValidEmail(sc, "Enter email address: ");
        String phone = Quizpersonregistration.readValidPhone(sc, "Enter phone number: ");

        
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        
        String line = String.format("%s|%s|%d|%s|%s|%s",
                fullName, id, age, email, phone, dateTime.format(formatter));

        
        Quizpersonregistration.saveLine(line);

        System.out.println("Record saved in personas.txt");
        sc.close();
    }
}

