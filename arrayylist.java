/*difference between array and arraylist in java,In java, an array is a fixed-size data structure that can hold a specific number of elements of the same type. Once an array is created, its size cannot be changed. On the other hand, an ArrayList is a resizable array implementation provided by the Java Collections Framework. It can grow or shrink dynamically as elements are added or removed.
here are some key differences between arrays and ArrayLists in Java:
1. Size: Arrays have a fixed size, while ArrayLists can grow or shrink dynamically as needed.
2. Type: Arrays can hold primitive types (e.g., int, char) and objects, while ArrayLists can only hold objects. However, you can use wrapper classes (e.g., Integer, Character) to store primitive types in an ArrayList.
3. Methods: Arrays do not have built-in methods for common operations like adding, removing, or searching for elements. ArrayLists, on the other hand, provide various methods such as add(), remove(), get(), and size() to perform these operations easily.
4. Performance: Arrays are generally faster than ArrayLists for accessing and manipulating elements because they are stored in contiguous memory locations. ArrayLists, being dynamic, may require resizing and copying of elements when the capacity is exceeded, which can lead to performance overhead.*/
import java.util.ArrayList;
import java.util.Collections;
public class arrayylist {
    public static void main(String[] args) {
    ArrayList<Integer> list = new ArrayList<Integer>();
    //add elements
    list.add(0);
    list.add(2);
    list.add(3);
    System.out.println(list);

    //get elements
    int element = list.get(2);
    System.out.println(element);

    //add element in between
    list.add(1,1);
    System.out.println(list);

    //set element
    list.set(2,5);
    System.out.println(list);

    //delete element
    list.remove(1);
    System.out.println(list);

    //size of arraylist
    int size = list.size();
    System.out.println(size);

    //looping through arraylist
    for(int i=0;i<list.size();i++){
        System.out.print(list.get(i)+" ");
    }
    System.out.println();
    
    //sorting arraylist
    Collections.sort(list);
    System.out.println(list);
}
}