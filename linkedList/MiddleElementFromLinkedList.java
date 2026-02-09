import java.util.ArrayList;
public class MiddleElementFromLinkedList {
    Node head;
    class Node{
        int data;
        Node ptr; 
        Node(int data){
            this.data = data;
            this.ptr =null;
        }  
    }

    public void insertAtEnd(int data){
        if(head==null){
            head = new Node(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;
        while(temp.ptr!=null){
           temp=temp.ptr;
        }
        temp.ptr=newNode;
        return ;
    }

    // 10 20 30 40

    // public void middleNode(){
    //     int count=0;
    //     ArrayList<Node> list = new ArrayList<Node>();
    //     Node temp = head;
    //     while(temp!=null){
    //         ++count;
    //         list.add(temp);
    //         temp=temp.ptr;
    //     }
        
    //         Node t = list.get((count/2));
    //         System.out.println(t.data);
        

    //     return ;

    // }

     public void middleNode(){
        Node slow  = head;
        Node fast  = head;
        while (fast != null && fast.ptr != null) {
            slow=slow.ptr;
            fast=fast.ptr.ptr;
        }
        System.out.println(slow.data);

    }



    public void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"-->");
            temp=temp.ptr;
        }
        System.out.println("Null");
    }
    public static void main(String[] args) {
        MiddleElementFromLinkedList l = new MiddleElementFromLinkedList();

        l.insertAtEnd(10);
        l.insertAtEnd(20);
        l.insertAtEnd(30);
        l.insertAtEnd(40);
        l.insertAtEnd(50);
           l.display();

           l.middleNode();
    }
}
