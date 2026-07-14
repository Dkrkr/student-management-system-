package com.sms;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Entry point for the Student Management System.
 * Provides a simple console menu to manage student records.
 */
public class SMSApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager("students.txt");

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    showStatistics();
                    break;
                case 0:
                    System.out.println("Exiting... Data has been saved. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n----------------- MENU -----------------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student (by name)");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Show Statistics");
        System.out.println("0. Exit");
        System.out.println("-----------------------------------------");
    }

    // ---------------- Menu Actions ----------------

    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        String name = readString("Name: ");
        String course = readString("Course: ");
        int year = readInt("Year (1-4): ");
        double marks = readDouble("Marks (0-100): ");
        String email = readString("Email: ");

        Student s = manager.addStudent(name, course, year, marks, email);
        System.out.println("Student added successfully with ID: " + s.getId());
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = manager.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        printHeader();
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        System.out.print("Search by (1) ID or (2) Name: ");
        int mode = readInt("");

        if (mode == 1) {
            int id = readInt("Enter ID: ");
            Optional<Student> found = manager.findById(id);
            if (found.isPresent()) {
                printHeader();
                System.out.println(found.get());
            } else {
                System.out.println("No student found with ID " + id);
            }
        } else {
            String keyword = readString("Enter name (or part of it): ");
            List<Student> results = manager.searchByName(keyword);
            if (results.isEmpty()) {
                System.out.println("No matching students found.");
            } else {
                printHeader();
                for (Student s : results) System.out.println(s);
            }
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int id = readInt("Enter ID of student to update: ");
        Optional<Student> found = manager.findById(id);
        if (found.isEmpty()) {
            System.out.println("No student found with ID " + id);
            return;
        }

        System.out.println("Leave a field blank to keep it unchanged.");
        String name = readString("New Name: ");
        String course = readString("New Course: ");
        String yearStr = readString("New Year: ");
        String marksStr = readString("New Marks: ");
        String email = readString("New Email: ");

        int year = yearStr.isEmpty() ? -1 : Integer.parseInt(yearStr);
        double marks = marksStr.isEmpty() ? -1 : Double.parseDouble(marksStr);

        boolean updated = manager.updateStudent(id, name, course, year, marks, email);
        System.out.println(updated ? "Student updated successfully." : "Update failed.");
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = readInt("Enter ID of student to delete: ");
        boolean deleted = manager.deleteStudent(id);
        System.out.println(deleted ? "Student deleted successfully." : "No student found with that ID.");
    }

    private static void showStatistics() {
        System.out.println("\n--- Statistics ---");
        System.out.println("Total Students : " + manager.getTotalStudents());
        System.out.printf("Average Marks  : %.2f%n", manager.getAverageMarks());
    }

    private static void printHeader() {
        System.out.printf("%-5s %-20s %-15s %-6s %-8s %-25s%n",
                "ID", "Name", "Course", "Year", "Marks", "Email");
        System.out.println("---------------------------------------------------------------------");
    }

    // ---------------- Input Helpers ----------------

    private static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
