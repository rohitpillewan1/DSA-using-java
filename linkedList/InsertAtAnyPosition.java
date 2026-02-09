
public class InsertAtAnyPosition {

    Node head;
    Node tail;
    class Node{
        int data;
        Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
    }

    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
       if(head == null) {
        head = newNode;
        return;
       }
       Node temp = head;
       while(temp.next != null) {
        temp = temp.next;
       }
       temp.next = newNode;
       return;
    }

    public void insertAtAnyPosition(Node prevNode,int data){
        Node newNode = new Node(data);
        newNode.next = prevNode.next;
        prevNode.next = newNode;
    }

    public void display(){
        Node temp = head;
        while(temp!=null) {
            System.out.print(temp.data+"->>>");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
            InsertAtAnyPosition i = new InsertAtAnyPosition();
            i.insertAtEnd(10);
            i.insertAtEnd(20);
            i.insertAtEnd(30);
            i.insertAtEnd(40);

            i.display();

            i.insertAtAnyPosition(i.head.next.next,100);

            System.out.println();

            i.display();
    }
}
