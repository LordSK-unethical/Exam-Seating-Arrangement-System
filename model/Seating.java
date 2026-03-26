package model;

/**
 * Seating Model Class
 * Represents a student's seat assignment
 */
public class Seating {
    private int id;
    private int studentId;
    private int seatNo;
    private String studentName;
    private String studentRollNo;

    // Default constructor
    public Seating() {
    }

    // Parameterized constructor
    public Seating(int studentId, int seatNo) {
        this.studentId = studentId;
        this.seatNo = seatNo;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(int seatNo) {
        this.seatNo = seatNo;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentRollNo() {
        return studentRollNo;
    }

    public void setStudentRollNo(String studentRollNo) {
        this.studentRollNo = studentRollNo;
    }

    @Override
    public String toString() {
        return "Seating{id=" + id + ", studentId=" + studentId + 
               ", seatNo=" + seatNo + ", name='" + studentName + 
               "', rollNo='" + studentRollNo + "'}";
    }
}