package Studentmanagement;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student[] s = new Student[100];

        int count = 0;
        int choice;

        do {

            System.out.println("\nSTUDENT MANAGEMENT SYSTEM");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Find Topper");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Exit");

            System.out.print("\nEnter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                // 1. Add Student
                case 1:

                    if (count == 100) {
                        System.out.println("Student array is full.");
                        break;
                    }

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    boolean duplicate = false;

                    for (int i = 0; i < count; i++) {
                        if (s[i].getId() == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (id <= 0 || duplicate) {
                        System.out.println("Invalid or duplicate ID.");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    if (name.trim().isEmpty() ||
                        dept.trim().isEmpty() ||
                        marks < 0 || marks > 100) {

                        System.out.println("Invalid student details.");
                        break;
                    }

                    s[count] = new Student(id, name, dept, marks);
                    count++;

                    System.out.println("Student added successfully.");
                    break;


                // 2. Display All Students
                case 2:

                    if (count == 0) {
                        System.out.println("No student records found.");
                    } else {

                        System.out.println("\nSTUDENT DETAILS");
                        System.out.println("ID\tName\tDepartment\tMarks");

                        for (int i = 0; i < count; i++) {

                            System.out.println(
                                s[i].getId() + "\t" +
                                s[i].getName() + "\t" +
                                s[i].getDepartment() + "\t\t" +
                                s[i].getMarks()
                            );
                        }
                    }
                    break;


                // 3. Search Student
                case 3:

                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {

                        if (s[i].getId() == id) {

                            System.out.println("\nStudent found:");
                            s[i].display();

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;


                // 4. Update Marks
                case 4:

                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    found = false;

                    for (int i = 0; i < count; i++) {

                        if (s[i].getId() == id) {

                            System.out.print("Enter New Marks: ");
                            marks = sc.nextDouble();

                            if (marks >= 0 && marks <= 100) {

                                s[i].setMarks(marks);

                                System.out.println("\nMarks updated successfully.");
                                System.out.println("Updated Marks: " +
                                        s[i].getMarks());

                            } else {
                                System.out.println("Invalid marks.");
                            }

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;


                // 5. Find Topper
                case 5:

                    if (count == 0) {
                        System.out.println("No student records found.");
                        break;
                    }

                    int max = 0;

                    for (int i = 1; i < count; i++) {

                        if (s[i].getMarks() > s[max].getMarks()) {
                            max = i;
                        }
                    }

                    System.out.println("\nTOPPER DETAILS");
                    s[max].display();

                    break;


                // 6. Display Passed Students
                case 6:

                    found = false;

                    System.out.println("\nPASSED STUDENTS");

                    for (int i = 0; i < count; i++) {

                        if (s[i].getMarks() >= 40) {

                            System.out.println(
                                "Student ID: " + s[i].getId() +
                                " | Name: " + s[i].getName() +
                                " | Marks: " + s[i].getMarks()
                            );

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No students have passed.");
                    }

                    break;


                // 7. Exit
                case 7:

                    System.out.println("\nExiting Student Record Management System.");
                    System.out.println("Thank you!");

                    break;


                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}
