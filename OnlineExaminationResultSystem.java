
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn;
    String name;
    Integer marks;
    Result resultStatus;

    Student(String usn, String name, int marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks;
        determineResult();
    }

    void determineResult() {
        int m = marks;

        if (m == -1) {
            resultStatus = Result.ABSENT;
        } else if (m >= 40) {
            resultStatus = Result.PASS;
        } else {
            resultStatus = Result.FAIL;
        }
    }

    void display() {
        int m = marks;

        System.out.println("\n----- EXAMINATION RESULT -----");
        System.out.println("USN           : " + usn);
        System.out.println("Name          : " + name);
        System.out.println("Marks         : " + m);
        System.out.println("Result Status : " + resultStatus);
    }
}

public class OnlineExaminationResultSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 if absent): ");
        int marks = sc.nextInt();

        if (marks < -1 || marks > 100) {
            System.out.println("Invalid Marks");
        } else {
            Student s = new Student(usn, name, marks);
            s.display();
        }

        sc.close();
    }
}
