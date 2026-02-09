// package Recursion;
import java.util.Scanner;
/*
   n=2 , pow = 8
       pow(8)
         /\
        /  \
       /    \
      /      \
 pow(4)       pow(4)
    / \
   /   \
  /     \
pow(2)
 / \
/   \
p(1)  p(1)  // base condition reach
   
 left side ko priority deni hai
 */
public class FindingPowerUsingRecursion {

    public static long power(int n,int pow) {
        if(pow == 1){
            return n;
        }else if(pow == 0){
            return 1;
        }

        long ans =  power(n, pow/2) ;
        // System.out.println(n*ans*ans);
        
        if(pow%2==0){
             System.out.println(n*ans*ans);
            return ans*ans;
        }else{
            System.out.println(n*ans*ans);
           return n*ans*ans;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int pow;
        System.out.println("Enter the number : ");
        n=sc.nextInt();
        System.out.println("Enter the value of pow :");
        pow=sc.nextInt();
        long ans = power(n, pow);
        System.out.println(n+" to the power of "+pow+" is "+ans);
    }
}
