public class ReverseLinkedlistIteratively {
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

    public void reverseLinkedlist(){
        System.out.println(slow.data + " " + slow.next.data);
        System.out.println(head.data +" "+ head.next.data);
    }
    public void reverseLinkedListRecur(Node currentNode,Node prev,Node Next){
        if(currentNode  == null){
            head = prev;
            return;
        }
        Next = currentNode.next;
        currentNode.next = prev;
        prev  = currentNode;
        currentNode = Next;
        reverseLinkedListRecur(currentNode, prev, Next);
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

    public void recur(Node currentNode , Node prev){
        if(currentNode.next == null) {
            head = currentNode;
            currentNode.next = prev;
            return;
        }
        Node Next = currentNode.next;
        currentNode.next = prev;
        recur(Next,currentNode);
    }

    // 10 -> 20 -> 30 -> 40
    /*
       next = 20;
       currentNode.next = null;
       prev  = 10;
       currentNode = 20
       ===============
       next = 30;
       currentNode.next = 10;
       prev = 20;
       currentNode = 30

       ==============
       next = 40;
       currentNode.next = 20;
       prev = 30;
       currentNode = 40;

       =============
       next = null;
       currentNode.next = 30;
       prev = 40;
       currentNode = null;

       loop ended;
     */

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->>>");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        ReverseLinkedlistIteratively i = new ReverseLinkedlistIteratively();
        i.insertAtEnd(10);
        i.insertAtEnd(20);
        i.insertAtEnd(30);
        i.insertAtEnd(40);

       i.display();

        System.out.println();

        i.reverseLinkedlist();

        i.display();

        System.out.println();

        i.reverseLinkedListRecur(i.head,null,null );

        i.display();

        System.out.println();

        i.recur(i.head,null);

        i.display();


    }
}
