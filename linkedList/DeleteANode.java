
public class DeleteANode {

    Node head;
    Node tail;

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        return;
    }

    public void insertAtAnyPosition(Node prevNode, int data) {
        Node newNode = new Node(data);
        newNode.next = prevNode.next;
        prevNode.next = newNode;
    }

    public void deleteNode(int position) {
        Node temp = head;
        if (position == 0) {
            head = head.next;
            return;
        }
        for (int i = 0; temp .next!= null && i < position - 1; i++) {
            temp=temp.next;
        }

        if( temp.next==null) {
            return;
        }

        temp.next=temp.next.next;
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->>>");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        DeleteANode i = new DeleteANode();
        i.insertAtEnd(10);
        i.insertAtEnd(20);
        i.insertAtEnd(30);
        i.insertAtEnd(40);


        i.deleteNode(3);

        System.out.println();

        i.display();


    }
}
