import java.util.*;
public class DeleteMiddleElementFromStack {

    public static void deleteMiddleEle(Stack<Integer> stack , int n,int count) {
        if(count==n){
            stack.pop();
            return;
        }
        int ans=stack.pop();
        deleteMiddleEle(stack,n,count+1);
        stack.push(ans);
       

    }
    public static void main(String[] args) {
       Stack<Integer> stack = new Stack<Integer>();
       stack.push(1);
       stack.push(2);
       stack.push(3);
       stack.push(4);
       stack.push(5);
       stack.push(6);
       stack.push(7);
       deleteMiddleEle(stack,stack.size()/2,0);

       System.out.println(stack);
     
    }
}
