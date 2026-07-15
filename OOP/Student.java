// Define the Student class
class Student {
    // States (Variables)
    int studentId;
    String studentName;
    String grade;

    // Constructor to initialize student details
    Student(int id, String name, String studentGrade) {
        studentId = id;
        studentName = name;
        grade = studentGrade;
    }

    // Behavior (Method) to display student details
    void displayDetails() {
        System.out.println("ID: " + studentId + " | Name: " + studentName + " | Grade: " + grade);
    }
}

// Main class to run the program
public class Student {
    public static void main(String[] args) {
        System.out.println("--- Top Student Register ---");

        // Creating student objects
        main student1 = new main(1, "Sam", "10th");
        main student2 = new main(2, "Tom", "10th");
        main student3 = new main(3, "Aanya", "10th");
        main student4 = new main(4, "Rahul", "10th");
        main student5 = new main(5, "Jessica", "10th");

        // Displaying details for each student
        student1.displayDetails();
        student2.displayDetails();
        student3.displayDetails();
        student4.displayDetails();
        student5.displayDetails();
    }
}