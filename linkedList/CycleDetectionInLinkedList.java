public class CycleDetectionInLinkedList {
    Node head;
    class Node{
        int data;
        Node ptr;
            Node(int data) {
                this.data = data;
                this.ptr = null;
            }
    }

    public void insertAtEnd(int data){
        if(head==null){
            head = new Node(data);
            return;
        }
        Node++++++++++++++++++++++++++++++ newNode = new Node(data);
        Node temp = head;
        while(temp.ptr!=null){
           temp=temp.ptr;
        }
        temp.ptr=newNode;
        return ;
    }
    
    public void CycleDetection(){
        Node slow = head;
        Node fast = head;
        while(fast!= null && fast.ptr!= null && slow!= null){
            slow = slow.ptr;
            fast = fast.ptr.ptr;
            if(slow==fast){
                break;
            }
        }
        if(slow==fast){
            System.out.println("Cycle is detected !");
        }
        if(fast.ptr==null || fast == null){
            System.out.println("Cycle is not detected !");
        }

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
        CycleDetectionInLinkedList l1 = new CycleDetectionInLinkedList();
        l1.insertAtEnd(60);
        l1.insertAtEnd(50);
        l1.insertAtEnd(40);
        l1.insertAtEnd(30);
        l1.insertAtEnd(20);


        l1.display();

        Node temp =l1. head;
        while(temp.ptr!=null){
            temp = temp.ptr;
        }
        temp.ptr=l1.head;


        

        l1.CycleDetection();

    }
    
}
