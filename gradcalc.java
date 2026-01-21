import java.util.Scanner;

public class CGPACalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student CGPA: ");
        double cgpa = sc.nextDouble();

        if (cgpa >= 3.75 && cgpa <= 4.00) {
            System.out.println("Grade: A+");
        } 
        else if (cgpa >= 3.50) {
            System.out.println("Grade: A");
        } 
        else if (cgpa >= 3.00) {
            System.out.println("Grade: A-");
        } 
        else if (cgpa >= 2.75) {
            System.out.println("Grade: B+");
        } 
        else if (cgpa >= 2.50) {
            System.out.println("Grade: B");
        } 
        else if (cgpa >= 2.00) {
            System.out.println("Grade: C");
        } 
        else if (cgpa >= 1.00) {
            System.out.println("Grade: D");
        } 
        else if (cgpa >= 0.00) {
            System.out.println("Grade: F");
        } 
        else {
            System.out.println("Invalid CGPA");
        }

        sc.close();
    }
}
