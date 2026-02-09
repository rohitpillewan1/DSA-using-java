package Recursion;
import linkedList.*;
import java.util.Scanner;
public class CountOfNumberOfStairs2 {

    public static int stairsCount(int n){
        if(n==1)return 1;
        else if(n==2)return 2;

        return stairsCount(n-1) + stairsCount(n-2);

    }
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter stairs position :");
        n=sc.nextInt();
        int ans = stairsCount(n);
        System.out.println("Answer is -->"+ans);
    }
}
