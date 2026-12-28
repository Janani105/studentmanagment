package Studentmanagement;

public class Student {

    // Private variables
    private int id;
    private String name;
    private String department;
    private double marks;

    // No-argument constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(int id, String name, String department, double marks) {
        setId(id);
        setName(name);
        setDepartment(department);
        setMarks(marks);
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getMarks() {
        return marks;
    }

    // Setter methods
    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        }
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public void setDepartment(String department) {
        if (department != null && !department.trim().isEmpty()) {
            this.department = department;
        }
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
    }

    // Display student details
    public void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);

        if (marks >= 40) {
            System.out.println("Result: Passed");
        } else {
            System.out.println("Result: Failed");
        }
    }
}
