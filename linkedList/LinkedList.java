public class LinkedList {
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

     public void rotateRight( int k) {
      Node tempHead = head;
      while(k!=0){
          tempHead = head;
          if(tempHead.ptr.ptr==null){
              tempHead.ptr.ptr = head;
              tempHead.ptr=null;
              head=tempHead;
              k--;
          }
          tempHead = tempHead.ptr;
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
        LinkedList l = new LinkedList();

        l.insertAtEnd(10);
        l.insertAtEnd(20);
        l.insertAtEnd(30);
        l.insertAtEnd(40);
        l.insertAtEnd(50);

        l.rotateRight( 2);

           l.display();
    }
}
