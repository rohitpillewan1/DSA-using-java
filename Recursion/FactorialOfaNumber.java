package Recursion;
import java.util.*;
import java.util.Scanner.*;
public class FactorialOfaNumber {

    public static int getFactorial(int n){
        
            if(n==0){
                return 1;
            }

            return n*getFactorial(n-1);
    }       public static void main(String[] args) {
        int n;
        System.out.println("Enter the number :");
        Scanner sc = new Scanner(System.in);
        n=sc.nextInt();

        int ans=getFactorial(n);
        System.out.println("Factorial of a given number is :"+ans);
    }
}
