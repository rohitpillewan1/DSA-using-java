import java.util.*;
public class DequeueExample{
    public static void main(String[] args) {
        Deque<Integer> queue = new ArrayDeque<Integer>();
        queue.addFirst(1);
        queue.addFirst(2);
        queue.addFirst(3);
        queue.addFirst(4);
        queue.addFirst(5);
        queue.offerFirst(6);
        System.out.println(queue); 
        queue.removeFirst(); 
        queue.pollFirst();
        System.out.println(queue);

        Deque<Integer> queue2 = new ArrayDeque<Integer>();
        queue2.addLast(100);
        queue2.addLast(200);
        queue2.addLast(300);
        queue2.addLast(400);
        queue2.offerLast(500);
        System.out.println(queue2);
        queue2.removeLast();
        System.out.println(queue2.peekLast());
    }
}