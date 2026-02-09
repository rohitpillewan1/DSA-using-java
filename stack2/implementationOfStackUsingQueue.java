import java.util.*;
public class implementationOfStackUsingQueue{
    static Queue<Integer> queue1 = new LinkedList<Integer>();
    static Queue<Integer> queue2 = new LinkedList<Integer>();
    public static void push(int data){
        if(!queue1.isEmpty()){
            while(!queue1.isEmpty()){
                int ele = queue1.remove();
                queue2.add(ele);
            }
        }
        queue1.add(data);

        if(!queue2.isEmpty()){
            while(!queue2.isEmpty()){
                int ele = queue2.remove();
                queue1.add(ele);
            }
        }
    }

    public static int pop(){
        if(queue1.isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }else{
            return queue1.remove();
        }
    }
    public static void main(String[] args) {
        push(1);
        push(2);
        push(3);
        push(4);
        System.out.println(pop());
        System.out.println(pop());
        System.out.println(pop());
        System.out.println(pop());
        System.out.println(pop());
        
        
    }
}