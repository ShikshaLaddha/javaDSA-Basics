import java.util.*;
public class unionOfSetHASHMAP {
        public static int union(int arr1[],int arr2[]){
            HashSet<Integer> set=new HashSet<>();
            for(int i=0;i<arr1.length;i++){
                set.add(arr1[i]);
            }
            for(int j=0;j<arr2.length;j++){
                set.add(arr2[j]);
            }
            return set.size();
        }
    public static void main(String[] args){
        int arr1[]={9,7,3};
        int arr2[]={6,9,3,2,9,4};
        int ans=union(arr1,arr2);
        System.out.println(ans);
    }
}

