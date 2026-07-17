//hashset is a collection that contains no duplicate elements.
//to add elements in hashset it takes O(1) on average, which is const hence effective.
//to remove elements in hashset it takes O(1) on average, which is const hence effective.
//to contain elements in hashset it takes O(1) on average, which is const hence effective.
import java.util.HashSet;
import java.util.Iterator;
public class MY_hashset {
    public static void main(String[] args){
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1);
        System.out.println("Set size is: "+set.size());
        System.out.println("Set elements are: "+set);
        if(set.contains(1)){
            System.out.println("Set contains 1");
        }
        if(!set.contains(6)){
            System.out.println("Set does not contain 6");
        }
        set.remove(1);
        System.out.println("Set size is after removal: "+set.size());
        System.out.println("Set elements are after removal: "+set);
        if(!set.contains(1)){
            System.out.println("Set does not contain 1-we removed it");
        }
        Iterator it = set.iterator();

        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}
