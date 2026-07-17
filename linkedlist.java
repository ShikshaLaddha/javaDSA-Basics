/*linked list
    .variable size
    non contiguous memory allocation
    insert in O(1)
    search in O(n)
*/

public class linkedlist {
    Node head;
    private int size;
    linkedlist(){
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
    public void deleteFirst(){
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        size--;
        head=head.next;
    }
    public void deleteLast(){
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        size--;
        if(head.next==null){
            head=null;
            return;
        }
           Node secondlast = head;
           Node last= head.next;
        while(last.next!=null){
            secondlast=secondlast.next;
            last=last.next;
        }
        secondlast.next=null;
    }
    public int getSize(){
        return size;
    }
    public static void main(String[] args){
      linkedlist list = new linkedlist();
      list.addFirst("a");
      list.addFirst("is");
      list.printlist();

      list.addLast("list");
      list.printlist();

      list.addFirst("this");
      list.printlist();

      list.deleteFirst();
      list.printlist();

      list.deleteLast();
      list.printlist();

      System.out.println("Size of the list: " + list.getSize());
    }
}
