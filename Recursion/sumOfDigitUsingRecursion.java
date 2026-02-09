
import java.util.Scanner;

public class sumOfDigitUsingRecursion {

    public static int sumOfDigit(int n){
        if(n==0){
            return n;
        }

        return (n%10)+sumOfDigit(n/10);
    }
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        n=sc.nextInt();
        int ans=sumOfDigit(n);
        System.out.println("Sum -->"+ans);
    }
    
}
