import java.util.*;
public class StackImplementation {
    public static int stack[];
    public static int top=-1;
    public static int n;
    Scanner sc= new Scanner(System.in);
        StackImplementation(){
         System.out.println("Enter the size of stack");
          n=sc.nextInt();
         stack = new int[n];
        }
        void push(int n){
          if(top>n-1){
            System.out.println("Stack is Overflow");
          }else{
            top=top+1;
            stack[top]=n;
          }
        }
        void pop(){
            if(top<0){
                System.out.println("Stack is underflow");
            }else{
              stack[top]=0;
              top=top-1;
            }
        }

        void display(){
            if(top==-1){
                System.out.println("Stack is underflow ");
            }
            while(top!=-1){
                System.out.println("|"+stack[top]+"|");
                top--;
            }
        }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        StackImplementation s = new StackImplementation();
        int item;
        for(int i=0;i<n;i++) {
            item=sc.nextInt();
            s.push(item);
        }
        s.pop();
        s.display();
    }
}
