import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		System.out.println("Enter assignment marks: ");
        int m = sc.nextInt();

        if (m <= 40)
            System.out.println("F - Fail");
        else if (m <= 49)
            System.out.println("F+ - Marginal Fail");
        else if (m <= 54)
            System.out.println("D - Pass");
        else if (m <= 64)
            System.out.println("C - Pass");
        else if (m <= 69)
            System.out.println("B - Credit");
        else if (m <= 74)
            System.out.println("B+ - Credit");
        else if (m <= 79)
            System.out.println("A - Distinction");
        else if (m <= 100)
            System.out.println("A+ - Distinction");
        else
            System.out.println("Please enter marks between 0 to 100");
    }
}