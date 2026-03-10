package Week1;
import java.util.Scanner;
public class q16 {
    public static void main(String[] args) {
    	boolean expression1 = (5 > 3);
    	boolean expression2 = (8 > 5);
    	System.out.println("Logical AND: " + (expression1 && expression2));
    	boolean expression3 = (5 > 3);
    	boolean expression4 = (2 > 5);
    	System.out.println("Logical OR: " + (expression3 || expression4));
    	boolean expression5 = !(5 == 10);
    	System.out.println("Logical NOT: " + expression5);
    }
}
