package Week1;
import java.util.Scanner;
public class q9 {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	System.out.print("Enter the principal amount: ");
    	double principal = sc.nextDouble();
    	System.out.print("Enter the rate of interest: ");
    	double rate = sc.nextDouble();
    	System.out.print("Enter the time period: ");
    	double time = sc.nextDouble();
    	double interest = (principal * rate * time) / 100;
    	System.out.println("Simple Interest: " + interest);
    }
}
