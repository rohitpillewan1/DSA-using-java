    1   `import java.util.*;
i mport java.util.Scanner;
public class    RedundantBracket {

    public static boolean redundantBracket(String str) {
        char ch[]=str.toCharArray();
        boolean b=true;
        Stack<Character> stack=new Stack<Character>();
        for(int i=0;i<ch.length;i++){
            if(ch[i]=='(' || ch[i]=='*'||ch[i]=='/'||ch[i]=='+'||ch[i]=='-'){
                stack.push(ch[i]);
            }
            if(ch[i]==')'){
                b=true;
              while(stack.peek()!=')'){
                char s = stack.pop();
               if(s=='*'||s=='/'||s=='+'||s=='-'){
                b=false;
               }
               stack.pop();
              }
            }
        }

        return b;

       
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str;
        System.out.println("Enter the string :");
        str=sc.nextLine();
       boolean b = redundantBracket(str);

       System.out.println(b);
    }
}
