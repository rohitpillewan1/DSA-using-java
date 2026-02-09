import java.util.*;
public class ImplementQueueUsingStack {
    static Stack<Integer> stack = new Stack<Integer>();
    static Stack<Integer> queue = new Stack<Integer>();
    public static void enQueue(Integer value) {
        stack.push(value);
    }

    public static int deQueue(){
       if(stack.empty() && queue.empty()){
            System.out.println("Queue is empty");
            return 0;
       }
       int ele;
       if(queue.empty()){
        while(!stack.empty()){
            ele=stack.pop();
            queue.add(ele);
        }
       }

       return queue.pop();

    }


    public static void main(String[] args) {
        enQueue(10);
        enQueue(12);
        enQueue(13);
        enQueue(14);
        enQueue(15);

        System.out.println(deQueue());
        System.out.println(deQueue());
        
        enQueue(100);

        System.out.println(deQueue());
        System.out.println(deQueue());
        System.out.println(deQueue());
        System.out.println(deQueue());
        
        

        
    }
}
