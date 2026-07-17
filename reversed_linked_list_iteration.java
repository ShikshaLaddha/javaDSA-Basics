import org.w3c.dom.Node;

public class reversed_linked_list_iteration {
    Node head;
    private int size;
    reversed_linked_list_iteration(){
        this.size=0;
    }
    class Node {
        String data;
        Node next;
        public Node(String data){
            this.data=data;
            this.next=null;
            size++;
        }   
    }
       public void addFirst(String data)
         {
          Node newNode = new Node(data);
          if(head==null){
                head=newNode;
                return;
          }
                newNode.next=head;
                head=newNode;
         }
        public void addLast(String data){
            Node newNode = new Node(data);
            if(head==null){
                head=newNode;
                return;
            }
            Node currentNode = head;
            while(currentNode.next!=null){
                currentNode=currentNode.next;
            }
            currentNode.next=newNode;   
    }
    public void printlist(){
        Node currentNode = head;
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        while(currentNode!=null){
            System.out.print(currentNode.data+"->");
            currentNode=currentNode.next;
        }
        System.out.println("null");
    }
    public void reverseIterate(){
        if(head == null || head.next == null){
            return;
        }
        Node preNode=head;
        Node currNode=head.next;
        while(currNode!=null){
            Node nextNode=currNode.next;
            currNode.next=preNode;

            //update
            preNode=currNode;
            currNode=nextNode;
        }
        head.next=null;
        head=preNode;
    }
    public static void main(String[]args){
        reversed_linked_list_iteration list = new reversed_linked_list_iteration();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");
        list.addLast("D");
        list.printlist();
        list.reverseIterate();
        list.printlist();
    }
}
