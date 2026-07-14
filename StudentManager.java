package com.sms;

import java.io.*;
import java.util.*;

/**
 * Handles all business logic: add, view, update, delete, search
 * and saving/loading student records to/from a text file so that
 * data is not lost when the program closes.
 */
public class StudentManager {
    private final List<Student> students = new ArrayList<>();
    private final String fileName;
    private int nextId = 1;

    public StudentManager(String fileName) {
        this.fileName = fileName;
        loadFromFile();
    }

    // ---------------- Core CRUD Operations ----------------

    public Student addStudent(String name, String course, int year, double marks, String email) {
        Student s = new Student(nextId++, name, course, year, marks, email);
        students.add(s);
        saveToFile();
        return s;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Optional<Student> findById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst();
    }

    public List<Student> searchByName(String keyword) {
        List<Student> result = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(lowerKeyword)) {
                result.add(s);
            }
        }
        return result;
    }

    public boolean updateStudent(int id, String name, String course, int year, double marks, String email) {
        Optional<Student> found = findById(id);
        if (found.isPresent()) {
            Student s = found.get();
            if (name != null && !name.isEmpty()) s.setName(name);
            if (course != null && !course.isEmpty()) s.setCourse(course);
            if (year > 0) s.setYear(year);
            if (marks >= 0) s.setMarks(marks);
            if (email != null && !email.isEmpty()) s.setEmail(email);
            saveToFile();
            return true;
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) saveToFile();
        return removed;
    }

    public double getAverageMarks() {
        if (students.isEmpty()) return 0;
        double total = 0;
        for (Student s : students) total += s.getMarks();
        return total / students.size();
    }

    public int getTotalStudents() {
        return students.size();
    }

    // ---------------- File Handling ----------------

    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (Student s : students) {
                writer.println(s.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File file = new File(fileName);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Student s = Student.fromCSV(line);
                students.add(s);
                if (s.getId() >= nextId) {
                    nextId = s.getId() + 1;
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
