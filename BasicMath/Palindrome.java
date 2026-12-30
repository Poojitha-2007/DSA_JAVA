package BasicMath;
import java.util.*;
public class Palindrome {
	public static void main(String[] args) {
            Scanner s = new Scanner(System.in);
            System.out.println("Enter the value of n: ");
            int n = s.nextInt();
            int x = n;
            int sum = 0;
            while(n!=0) {
            	int reverse = n%10;
            	sum = sum*10+reverse;
            	n=n/10;
            }
            if(x==sum) {
            	System.out.println("Given number is a palindrome");
            }
            else {
            	System.out.println("Given number is not a palindrome");
            }
	}

}
