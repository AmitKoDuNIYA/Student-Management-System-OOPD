package AmitGurung;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<Double> grades = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add student  2. Display students  3. Average grade  4. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    addStudent(sc);
                    break;
                case "2":
                    displayStudents();
                    break;
                case "3":
                    showAverage();
                    break;
                case "4":
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void addStudent(Scanner sc) {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Grade: ");
        try {
            double grade = Double.parseDouble(sc.nextLine().trim());
            names.add(name);
            grades.add(grade);
            System.out.println("Student added.");
        } catch (NumberFormatException e) {
            System.out.println("Grade must be a number.");
        }
    }

    static void displayStudents() {
        if (names.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i) + " - " + grades.get(i));
        }
    }

    static void showAverage() {
        if (grades.isEmpty()) {
            System.out.println("No grades yet.");
            return;
        }
        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        System.out.printf("Average grade: %.2f%n", sum / grades.size());
    }
}