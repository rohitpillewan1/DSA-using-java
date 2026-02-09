class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedListExample {
    static Node node;

    public static void insertAtTail(int data) {
        if (node == null) {
            Node newNode = new Node(data);
            node = newNode;
            return;
        }
        Node temp = node;
        while (temp.next != null) {
            temp = temp.next;
        }
        Node newNode = new Node(data);
        temp.next = newNode;
    }

    public static void print() {
        Node temp = node;
        while (temp != null) {
            System.out.print(temp.data + "-->");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        insertAtTail(10);
        insertAtTail(20);
        insertAtTail(30);
        insertAtTail(40);

        print();
    }
}
