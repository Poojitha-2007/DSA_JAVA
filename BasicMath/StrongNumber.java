package BasicMath;

import java.util.Scanner;

public class StrongNumber {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
         int original = n;
        int sum = 0;
        if(n<=0) {
            System.out.println("Not Strong Number");
            return;
        }
        else {
            while(n>0) {
                int fact = 1;
                int digit = n%10;
            for(int i=1;i<=digit;i++) {
                fact*=i;
            }
            sum += fact;
            n/=10;
            }
        }
        if(sum==original) {
            System.out.println("Strong Number");
        }
        else {
            System.out.println("Not Strong Number");
        }14
    }
}
