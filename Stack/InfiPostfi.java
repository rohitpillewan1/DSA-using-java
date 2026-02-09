import java.util.Scanner;

public class InfiPostfi {
    public static char stack[],op[];
    public static int top1,top2;
   public InfiPostfi(){
        top1=-1;
        top2=-1;
        stack = new char[100];
        op = new char[100];
    }
   public static char precision(char ch){
        if(ch=='^'){
            return 3;
        }else if(ch=='*' || ch=='/'){
            return 2;
        }else if(ch=='+' || ch=='-'){   //(A+B)+(C-D*E)^((F-G)*H)
            return 1;
        }else{
            return 0;
        }
    }

  public static  void push(char ch){
        top1=top1+1;
        stack[top1]=ch;
    }

   public static char pop(){
        char temp=stack[top1];
        top1=top1-1;
        return temp;
    }
    public static void output(char ch){
        top2=top2+1;
        op[top2]=ch;
    }

    public static void postfix(char exp[]){
        char item,x;
        push('(');
        for(int i=0;i<exp.length;i++){
         x=pop();
         item=exp[i];
         if(item>='a' && item<='z' || item>='A' && item<='Z'){ //(A+B)+(C-D*E)^((F-G)*H)
           push(x);
           output(item);
         }else if(item=='('){
            push(x);
            push(item);
         }else if(item==')'){
            while(x!='('){
                output(x);
                x=pop();
            }
         }else if(precision(item)<=precision(x)){ //(A+B)+(C-D*E)^((F-G)*H)
            while(precision(item)<=precision(x)){
               output(x);
               x=pop();
            }
            push(x);
            push(item);
         }else if(precision(item)>precision(x)){
           push(x);
           push(item);
         }else{
            System.out.println("Invalid expresssion");
         }
        }
        for(int i=top1;stack[i]!='(';i--){
            
            x=pop();
            output(x);
        }
    }
    public static void display(){
        for(int i=0;i<=top2;i++){
        System.out.print(op[i]);
        }
    }
    

       public static void main(String[] args) {
        InfiPostfi c = new InfiPostfi();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the infix expression");
        String str = sc.next();
        char []arr=str.toCharArray();
        postfix(arr);
        display();
       
    }
}
