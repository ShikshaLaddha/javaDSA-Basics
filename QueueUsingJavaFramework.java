import java.util.*;

public class QueueUsingJavaFramework {
    public static void main(String[] args){
        //Queue<Integer> q = new LinkedList<>();//can be done by both LinkedList and ArrayDeque.there are quite a few differences between them. LinkedList is better for frequent insertion and deletion, while ArrayDeque is better for random access and iteration.
        Queue<Integer> q = new ArrayDeque<>(); //google the differences before placements.
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }   
    }
    
}
