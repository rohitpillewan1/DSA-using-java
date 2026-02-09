import java.util.*;
public class SortAstack {

    public static void sort(Stack<Integer> stack,int num){
       if(stack.empty() || (!stack.empty() && stack.peek()<num)){
        stack.push(num);
        return;
       }

       int temp = stack.pop();
       sort(stack,num);
       stack.push(temp);



    }

    public static void sortStack(Stack<Integer> stack){
        if(stack.empty()){
            return;
        }

        int num = stack.pop();
        sortStack(stack);

       sort(stack ,num);
    }
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<Integer>();
        stack.push(5);
        stack.push(-2);
        stack.push(9);
        stack.push(-7);
        stack.push(3);

        sortStack(stack);

        System.out.println(stack.peek());
    }
}
