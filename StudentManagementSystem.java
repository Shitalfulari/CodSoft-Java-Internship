import java.util.ArrayList;

public class StudentManagementSystem {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student Added Successfully!");
    }

    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void searchStudent(int rollNo) {

        for (Student s : students) {

            if (s.getRollNo() == rollNo) {
                System.out.println(s);
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    public void removeStudent(int rollNo) {

        for (Student s : students) {

            if (s.getRollNo() == rollNo) {

                students.remove(s);
                System.out.println("Student Removed Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    public void editStudent(int rollNo, String name, String grade) {

        for (Student s : students) {

            if (s.getRollNo() == rollNo) {

                s.setName(name);
                s.setGrade(grade);

                System.out.println("Student Updated Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }
}