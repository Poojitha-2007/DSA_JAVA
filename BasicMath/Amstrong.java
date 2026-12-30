package BasicMath;

import java.util.Scanner;

public class Amstrong {
    public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
         System.out.println("Enter the value of n: ");
         int n = s.nextInt();
         int x = n;
         int sum = 0;
         while(n!=0) {
        	 int reverse = n%10;
        	 sum = sum+(reverse*reverse*reverse);
        	 n/=10;
         }
         if(x==sum) {
         System.out.println("Given number is a amstrong number");
         }
         else {
        	 System.out.println("Given number is not a amstrong number");
         }
    }
}
