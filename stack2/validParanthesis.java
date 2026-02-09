import java.util.*;
public class validParanthesis {
    public static void main(String[] args) {
        String s="{[()]}";
      char str;
        Stack<Character> stack = new Stack<Character>();
        for(int i=0;i<s.length();i++){
            str=s.charAt(i);
            if(str=='{'||str=='['||str=='('){
                stack.push(str);
            }else{
                if((stack.peek()=='{' && str=='}' ) || (stack.peek()=='[' && str==']' ) || (stack.peek()=='(' && str==')' )){
                    stack.pop();
                }else{
                    System.out.println("false");
                    break;
                }
            }
        }
        if(stack.empty()){
            System.out.println(true);
        }else{
            System.out.println(false);
        }

    }
}
