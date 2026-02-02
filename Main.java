import java.util.ArrayList;
import java.util.Scanner;

public class Main {
        private ArrayList<Student> students = new ArrayList<>();
        private Scanner sc = new Scanner(System.in);
    // Add Student
        public void addstudent(){
            System.out.println("Enter ID: ");
            int id=sc.nextInt();

            System.out.println("Enter Name: ");
            String name=sc.nextLine();

            System.out.println("Enter Age: ");
            int age=sc.nextInt();

            System.out.println("Enter Marks:");
            double marks=sc.nextDouble();

            Student student = new Student(id,name,age,marks);
            students.add(student);

            System.out.println("Student add successfully!");
        }
    // View All Students
        public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("ID\tName\tAge\tMarks");
        for (Student s : students) {
            s.display();
        }
    }
    
}
