import java.util.*;
public class ReverseArrayUsingRecursion {

    public static void insertAtBottom(int num, Stack<Integer> stack){
       
        if(stack.empty()){
            stack.push(num);
            return;
        }

        int temp = stack.pop();

        insertAtBottom(num,stack);
        stack.push(temp);
       

    }
    public static void reverseStack(Stack<Integer> stack){
        if(stack.isEmpty()){
            return ;
        }
        int temp = stack.pop();
        reverseStack(stack);

        insertAtBottom(temp,stack);

        
    }


    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<Integer>();
        stack.push(5);
        stack.push(4);
        stack.push(3);
        stack.push(2);
        stack.push(1);

       
        reverseStack(stack);

         System.out.println(stack);
          System.out.println(stack.peek());

    }
}
