// Demonstrating Class, Object, Variables, Methods, Constructors,
// Static Members, and Method Nesting

class Student {

    // Instance variables
    String name;
    int marks;

    // Static variable
    static String schoolName = "Green Valley School";

    // Constructor
    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    // Method 1: Display student details
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("School: " + schoolName);
    }

    // Method 2: Check if marks are pass or fail
    void checkResult() {
        // Method nesting: calling another method inside a method
        displayDetails();  // calling displayDetails() inside checkResult()

        if (marks >= 35) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
    }

    // Static method
    static void schoolInfo() {
        System.out.println("School Name (Static): " + schoolName);
    }
}

public class Main {
    public static void main(String[] args) {

        // Calling static method
        Student.schoolInfo();

        // Creating object using constructor
        Student s1 = new Student("Ayesha", 88);

        // Calling nested method
        s1.checkResult();
    }
}

