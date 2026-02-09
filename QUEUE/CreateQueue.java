import java.util.*;
class Queue{
     int front ,rear ;
     int n;
     int queue[];
        Queue(){}
        Queue(int n){
            front = -1;
            rear = -1;  
            this.n = n;
            queue = new int[this.n];
           
        }
        public  void enQueue(int data){
            // System.out.println(front);
            if(rear==n-1){
                System.out.println("OverFlow");
            }else if(front==-1 && rear==-1){
                rear = rear + 1;
                front = front +1;
                queue[rear] = data;
            }else{
                rear = rear + 1;
                queue[rear] = data;
            }
           
        }

        public  void deQueue(){
            if(front==-1){
                System.out.println("underFlow");
            }else if(front==rear){
                rear=-1;
                front=-1;
            }else{
                front++;
            }
        }

        public  void display(){
            // System.out.println(front);
            if(front==-1){
                System.out.println("UnderFlow");
                return;
            }
            for(int i=front;i<=rear;i++){
                System.out.print(queue[i]+" ");
            }
        }
}
public class CreateQueue {
 
    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.enQueue(1);
        q.enQueue(2);
        q.enQueue(3);
        q.enQueue(4);
        q.enQueue(5);
        q.enQueue(5);

      

        q.display();

        System.out.println();
        q.deQueue();
        q.deQueue();
        q.deQueue();
        q.deQueue();
        q.deQueue();
        q.display();



        
        
        
    }
}
