package BasicMath;

import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int x = s.nextInt();
        int original = x;
        int sum = 0;
        while(x>0) {
            int rem = x%10;
            sum+=rem;
            x/=10;
        }
        if(original%sum==0) {
            System.out.println(sum);
    }
    else {
        System.out.println("-1");
    }
}
}
