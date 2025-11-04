package StudentNames;

import java.util.Scanner;

public class StudentIntegrationTest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();
        sc.nextLine(); 

        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        System.out.println("Enter marks in Math, Science, and English:");
        int math = sc.nextInt();
        int science = sc.nextInt();
        int english = sc.nextInt();

        StudentData student = new StudentData(id, name);
        MarksModule marks = new MarksModule(math, science, english);
        results result = new results();

        result.displayResult(student, marks);

        sc.close();
    }
}
