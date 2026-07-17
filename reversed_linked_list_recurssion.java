import org.w3c.dom.Node;
public class reversed_linked_list_recurssion {
    Node head;
    private int size;
    reversed_linked_list_recurssion(){
        this.size=0;
    }
    class Node {
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
            size++;
        }   
    }
       public void addFirst(int data)
         {
          Node newNode = new Node(data);
          if(head==null){
                head=newNode;
                return;
          }
                newNode.next=head;
                head=newNode;
         }
        public void addLast(int data){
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
    public Node reverserecurssion(Node head){
        if(head == null || head.next == null){
            return head;
        }
        Node newHead = reverserecurssion(head.next);
        head.next.next=head;
        head.next=null;
        return newHead;

    }
    public static void main(String[]args){
        reversed_linked_list_recurssion list = new reversed_linked_list_recurssion();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.printlist();
        list.head = list.reverserecurssion(list.head);
        list.printlist();
    }
}

