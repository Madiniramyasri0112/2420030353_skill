package myproject;
import java.util.*;
public class sum_squares {
	public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        Long n = sc.nextLong(); 

        if (n<=0) {
            System.out.println("Please enter a positive number");
        } 
        else {
            Long sumOfSquares = 0L; 
            for (Long i = 1L; i <= n; i++) { 
                sumOfSquares += i * i; 
            }
            System.out.println("The sum of squares up to " + n + " is: " + sumOfSquares);
        }
    }
}
