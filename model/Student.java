package model;

/**
 * Student Model Class
 * Represents a student in the system
 */
public class Student {
    private int id;
    private String name;
    private String rollNo;

    // Default constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(String name, String rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', rollNo='" + rollNo + "'}";
    }
}