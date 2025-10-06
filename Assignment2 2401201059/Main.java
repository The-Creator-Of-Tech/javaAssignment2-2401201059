import java.util.ArrayList;

// Abstract Class
abstract class Person1 {
    String name;
    String email;

    abstract void displayInfo();
}

// Student Class
class Student extends Person1 {
    int rollNo;
    String course;
    int marks;
    String grade;

    Student(String name, String email, int rollNo, String course, int marks, String grade) {
        this.name = name;
        this.email = email;
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        this.grade = grade;
    }

    @Override
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("----------------------");
    }
}

// RecordAction Class
class RecordAction {
    ArrayList<Student> studentList = new ArrayList<>(); // store all students

    void addStudent(Student s) {
        for (Student st : studentList) {
            if (st.rollNo == s.rollNo) {
                System.out.println("Error: Student with Roll No " + s.rollNo + " already exists.");
                return;
            }
        }
        studentList.add(s);
        System.out.println("Student added successfully:");
        s.displayInfo();
    }

    void deleteStudent(int rollNo) {
        Student toDelete = null;
        for (Student s : studentList) {
            if (s.rollNo == rollNo) {
                toDelete = s;
                break;
            }
        }
        if (toDelete != null) {
            studentList.remove(toDelete);
            System.out.println("Student deleted successfully:");
            toDelete.displayInfo();
        } else {
            System.out.println("Student not found with Roll No: " + rollNo);
        }
    }

    void updateStudent(int rollNo, int newMarks, String newGrade) {
        for (Student s : studentList) {
            if (s.rollNo == rollNo) {
                s.marks = newMarks;
                s.grade = newGrade;
                System.out.println("Student updated successfully:");
                s.displayInfo();
                return;
            }
        }
        System.out.println("Student not found with Roll No: " + rollNo);
    }

    void searchStudent(int rollNo) {
        for (Student s : studentList) {
            if (s.rollNo == rollNo) {
                System.out.println("STUDENT FOUND:");
                s.displayInfo();
                return;
            }
        }
        System.out.println("Student not found with Roll No: " + rollNo);
    }

    void viewAllStudents() {
        System.out.println("Displaying all students:");
        for (Student s : studentList) {
            s.displayInfo();
        }
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        RecordAction recordAction = new RecordAction();

        Student student1 = new Student("Alice","alice@example.com", 101, "Computer Science", 85, "A");
        Student student2 = new Student("Bob","bob@example.com", 102, "Information Technology", 90, "A");
        Student student3 = new Student("Charlie","charlie@example.com", 103, "Mathematics", 78, "B");

        recordAction.addStudent(student1);
        recordAction.addStudent(student2);
        recordAction.addStudent(student3);

        System.out.println("\n--- View All Students ---");
        recordAction.viewAllStudents();

        System.out.println("\n--- Search Student ---");
        recordAction.searchStudent(102);

        System.out.println("\n--- Update Student ---");
        recordAction.updateStudent(103, 80, "B+");

        System.out.println("\n--- Delete Student ---");
        recordAction.deleteStudent(101);

        System.out.println("\n--- View All Students After Updates ---");
        recordAction.viewAllStudents();
    }
}
