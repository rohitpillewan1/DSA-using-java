import java.util.*;

import javax.swing.plaf.synth.SynthSeparatorUI;
public class QueueImplementation {
    public static void main(String[] args) {
       Queue<Integer> q = new LinkedList<>();
       for(int i=0;i<10;i++) {
        q.add(i);
       }
       System.out.println( q );
       q.remove(); // remove function
       System.out.println(q.peek());
    
       System.out.println("Size of the Queue is "+q.size());
    }
}
