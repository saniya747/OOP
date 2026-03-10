package Week1;
import java.util.Scanner;
public class q14 {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	System.out.print("Enter amount in US dollars: ");
    	double dollars = sc.nextDouble();
    	System.out.print("Enter exchange rate: ");
    	double rate = sc.nextDouble();
    	double convertedAmount = dollars * rate;
    	System.out.println("Converted amount: " + convertedAmount);
    }
}
