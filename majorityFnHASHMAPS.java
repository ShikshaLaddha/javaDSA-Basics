import java.util.*;
public class majorityFnHASHMAPS {
    public static void majority(int arr[]){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        }   
            for(int key:map.keySet()){
                if(map.get(key)>arr.length/3){
                    System.out.println(key);
                    return;
                }
            }
        System.out.println(-1);
     }
    public static void main(String[] args){
        int arr[]={1,3,2,5,1,3,1,5,1};
        majority(arr);
    }
}
