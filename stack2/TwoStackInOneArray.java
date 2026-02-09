import java.util.Scanner;
import java.util.*;
public class TwoStackInOneArray {

    static int arr[];
    static int n;
    static int top1,top2;

    TwoStackInOneArray(int n){
        this.n=n;
        arr= new int[n];
        top1=-1;
        top2 = this.n;
        
    }

    public static void push1(int n){
        if(top2 - top1 > 1){
            top1++;
            arr[top1] = n;
        }else{
            System.out.println("Stack overflow");
        }
    }
    public static void push2(int n){
        if(top2-top1>1){
            top2--;
            arr[top2]=n;
        }else{
            System.out.println("Stack overflow");
        }
    }

    public static void pop1(){
        if (top1 >=0 ){
            top1--;
        }else{
            System.out.println("Stack is underflow");
        }
    }

    public static void pop2(){
        if(top2<n){
            top2++;
        }else{
            System.out.println("Stack is UnderFlow ");
        }
    }
    public static void display1(){
       if(top1==-1){
        System.out.println("stack is empty");
       }else{
        while(top1!=-1){
            System.out.println(arr[top1]);
            top1--;
        }
       }
    }
    public static void display2(){
        if(top2==n){
            System.out.println("stack is empty");
        }else{
            while(top2!=n){
                System.out.println(arr[top2]);
                top2++;
            }
        }
    }
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int n;
        // System.out.println("Enter the size of the stack");
        // n=sc.nextInt();
        TwoStackInOneArray t = new TwoStackInOneArray(6);
        push1(1);
        push1(2);
        push1(3);
        push2(6);
        push2(5);
        push2(4);
        pop1();
        pop1();
        pop1();
        push2(10);
        display1();
        pop2();
        pop2();
        pop2();
        pop2();
        System.out.println();
        display2();
        push1(2);
        push1(3);
        System.out.println();
        display1();

       
        
    }
}
