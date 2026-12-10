import java.util.Scanner;
 
public class Q7 {
    public static void main(String... args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter the assignment marks (0-100): ");
        int marks = sc.nextInt();
 
        String grade;
        String description;
 
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Enter a value from 0 to 100.");
            return;
        } else if (marks <= 40) {
            grade = "F";   description = "Fail";
        } else if (marks <= 49) {
            grade = "F+";  description = "Marginal Fail";
        } else if (marks <= 54) {
            grade = "D";   description = "Pass";
        } else if (marks <= 64) {
            grade = "C";   description = "Pass";
        } else if (marks <= 69) {
            grade = "B";   description = "Credit";
        } else if (marks <= 74) {
            grade = "B+";  description = "Credit";
        } else if (marks <= 79) {
            grade = "A";   description = "Distinction";
        } else {
            grade = "A+";  description = "Distinction";
        }
 
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("Description: " + description);
    }
}
