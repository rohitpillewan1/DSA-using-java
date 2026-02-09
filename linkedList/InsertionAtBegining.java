public class InsertionAtBegining {
    Node head;
    class Node{
        int data;
        Node next;
            Node(int data) {
                this.data = data;
                next=null;
            }
    }
    public void insertionAtBegining(int data) {
        Node newNode = new Node(data);
        if(head==null){
            head=newNode;
            return;
        }
        Node tempNode = head;
        head=newNode;
        newNode.next=tempNode;
    }

   
    public void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"-->");
            temp=temp.next;
        }
        System.out.println("Null");

        
    }

    public static void main(String[] args) {
        InsertionAtBegining i = new InsertionAtBegining();

        i.insertionAtBegining(10);
        i.insertionAtBegining(20);
        i.insertionAtBegining(30);
        i.insertionAtBegining(40);
        i.insertionAtBegining(50);

        i.display();

        System.out.println();
        
    }
}
