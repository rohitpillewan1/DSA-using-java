package Recursion;

//Using iterative method

public class FibonaciiSeries {
    public static void main(String[] args) {
        int n = 7;
        int f1=0,f2=1,f3=0;
        if(n==0 || n==1) {
            System.out.print(f1+" "+f2+" ");
        }else{
            System.out.print(f1+" "+f2+" ");
            int i=2;
            while(i<n) {
             f3=f1+f2;
             System.out.print(f3+" ");
             f1=f2;
             f2=f3;
             i++;
            }
        }
    }
}
