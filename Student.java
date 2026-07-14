package com.sms;

/**
 * Represents a single Student record.
 */
public class Student {
    private int id;
    private String name;
    private String course;
    private int year;
    private double marks;
    private String email;

    public Student(int id, String name, String course, int year, double marks, String email) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.year = year;
        this.marks = marks;
        this.email = email;
    }

    // ---------- Getters ----------
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public int getYear() { return year; }
    public double getMarks() { return marks; }
    public String getEmail() { return email; }

    // ---------- Setters ----------
    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setYear(int year) { this.year = year; }
    public void setMarks(double marks) { this.marks = marks; }
    public void setEmail(String email) { this.email = email; }

    /**
     * Converts this student into a single CSV line for saving to file.
     * Commas inside fields are replaced to keep the file format simple.
     */
    public String toCSV() {
        return id + "," + safe(name) + "," + safe(course) + "," + year + "," + marks + "," + safe(email);
    }

    private String safe(String value) {
        return value == null ? "" : value.replace(",", " ");
    }

    /**
     * Rebuilds a Student object from a saved CSV line.
     */
    public static Student fromCSV(String line) {
        String[] parts = line.split(",", -1);
        int id = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        String course = parts[2].trim();
        int year = Integer.parseInt(parts[3].trim());
        double marks = Double.parseDouble(parts[4].trim());
        String email = parts[5].trim();
        return new Student(id, name, course, year, marks, email);
    }

    @Override
    public String toString() {
        return String.format("%-5d %-20s %-15s %-6d %-8.2f %-25s",
                id, name, course, year, marks, email);
    }
}
