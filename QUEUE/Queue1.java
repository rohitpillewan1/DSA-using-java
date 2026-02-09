package QUEUE;


public class Queue1 {
    static int front;
    static int rear;
    static   int arr[];

    public Queue1(int n){
        arr = new int[n];
        front = rear = -1;
    }
    public static void enqueue(int x){
        if(front == -1){
            front++;
            rear++;
        }else if(rear ==arr.length-1){
            System.out.println("Queue is fulll");
        }else{
            arr[rear++]=x;
        }
    }

    public static int dequeue(){
        int temp=0;
        if(front==-1){
            System.out.println("No element are present");
        }else if(front==arr.length-1){
            System.out.println("queue is empty !");
        }else{
             temp = arr[front];
            front--;
        }
        return temp;
    }

    public static void display(){
        for(int i=front;i<rear;i++){
            System.out.println(arr[i]);
        }
    }
    public static void main(String[] args) {
        Queue1 q = new Queue1(4);
        enqueue(1);
        enqueue(2);
        enqueue(3);
        enqueue(4);

        // int ans=dequeue();
        // // ans=dequeue();


        display();
    }
}
