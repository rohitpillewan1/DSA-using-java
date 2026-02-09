package Recursion;
import java.util.Scanner;

public class FindNthFibonaciSeries {

    public static int fibo(int n){
        if(n==0||n==1){
            return n;
        }

        int res =  fibo(n-1) + fibo(n-2);
        return res;
    }
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int ans = fibo(n);
        System.out.println("N th fibonacii number is : "+ans);
    }
}
