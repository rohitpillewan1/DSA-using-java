public class revrseLinkedList2 {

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
    public void display(){
        Node temp = head;
        while(temp!=null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public void reverseLL(Node rightAdd,Node leftAdd,Node leftPrev,Node rightNext) {
            Node currentNode = leftAdd;
            Node Next = null;
            Node prev = null;
            Node r= rightAdd.next;
        while(currentNode!=r){
            Next = currentNode.next;
            currentNode.next = prev;
            prev = currentNode;
            currentNode = Next;
        }
        currentNode = prev;
       leftPrev .next= rightAdd;
       leftAdd.next=rightNext;
    }

    public void findMidLL(int left,int right){
        Node temp = head;
        Node leftAdd = null;
        Node rightAdd = null;
        Node leftPrev = null;
        Node prev = null;
        while(temp!=null) {
           if(temp.data==left) {
            leftPrev = prev;
            leftAdd = temp;
           }else if(temp.data==right) {
            rightAdd = temp;
           }
           prev = temp;
           temp=temp.next;
        }
      reverseLL(rightAdd,leftAdd,leftPrev,rightAdd.next);
        // System.out.println(leftPrev.data+" "+leftAdd.data+" "+rightAdd.data+" "+rightAdd.next.data);
    }
    public static void main(String[] args) {
        revrseLinkedList2 l = new revrseLinkedList2();
        l.insertAtEnd(1);
        l.insertAtEnd(2);
        l.insertAtEnd(3);
        l.insertAtEnd(4);
        l.insertAtEnd(5);
        l.insertAtEnd(7);
        l.insertAtEnd(8);

        l.display();

        System.out.println();
        l.findMidLL(2,4);

        System.out.println();

        l.display();
    }
}
