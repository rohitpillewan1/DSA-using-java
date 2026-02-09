import java.util.*;
public class StackImplementation{
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        System.out.println("Top element is before pop "+s.peek()); // return top most element
        
        s.pop();

        System.out.println("Top element is after pop "+s.peek());
        System.out.println();

        System.out.println(s.empty());
        System.out.println();

        System.out.println(s.search(3));
       

      
    }
}