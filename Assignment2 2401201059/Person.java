abstract public class Person{
    String name;
    String email;

    abstract void displayInfo();
}


class Student extends Person{
    int rollNo;
    String course;
    int marks;
    String grade;
    Student (String name, String email, int rollNo, String course,int marks,String grade){
        this.name = name;
        this.email = email;
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        this.grade = grade;
    }

    void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}


class RecordAction{
    void addStudent(Student s){
        System.out.println("Student added successfully:");
        s.displayInfo();
    }
    void deleteStudent(Student s){
        System.out.println("Student deleted successfully:");
        s.displayInfo();
    }
    void updateStudent(Student s, int newMarks, String newGrade){
        s.marks = newMarks;
        s.grade = newGrade;
        System.out.println("Student updated successfully:");
        s.displayInfo();
    }
    void searchStudent(int rollNo, Student s){
        System.out.println("STUDENT FOUND:");
        s.displayInfo();
    }

   }

public class Main{
    public static void main(String[] args) {
        Student student1 = new Student("Alice","alice@example.com", 101, "Computer Science", 85, "A");
        Student student2 = new Student("Bob","bob@example.com", 102, "Information Technology", 90, "A");
        Student student3 = new Student("Charlie","charlie@example.com", 103, "Mathematics", 78, "B");

        RecordAction recordAction = new RecordAction();
        recordAction.addStudent(student1);
        recordAction.addStudent(student2);
        recordAction.addStudent(student3);
    }
}