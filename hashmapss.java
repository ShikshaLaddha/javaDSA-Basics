import java.util.*;
public class hashmapss {
    public static void main(String[] args) {
        HashMap<String , Integer> map = new HashMap<>();
        map.put("India",120);
        map.put("USA", 30);
        map.put("China", 150);
        System.out.println(map);
        map.put("China",180);//since china is already present in the map it will update the value of china to 180
        map.put("Russia", 20);//since russia is not present in the map it will add the key value pair to the map
        System.out.println(map);
        if(map.containsKey("India")){//it will check if the key is present in the map or not
            System.out.println("India is present in the map");
        }
        else{
            System.out.println("India is not present in the map");
        }
        System.out.println(map.get("India"));//it will return the value of the key india
        System.out.println(map.get("Indonasia"));//it will return null since the key is not present in the map
        /*int arr[]={1,2,3};
        for(int i=0;i<=3;i++){
        System.out.print(array[i]+" ");}*/  //one way of iteration

        /*int arr[]={1,2,3};
        for(int val:arr){
            System.out.print(val+" ");
        }*/  //another way of iteration

        //in Hashmap we can iterate through the key value pair using entry set
        for(Map.Entry<String,Integer> e:map.entrySet()){
            System.out.println(e.getKey()+" "+e.getValue());
        }

        //another way of iteration is using key set
        Set<String> keys = map.keySet();
        for(String key:keys){
            System.out.println(key+" "+map.get(key));
        }
        map.remove("Russia");//it will remove the key value pair of russia from the map
        System.out.println(map);
}
}