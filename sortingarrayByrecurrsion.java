public class sortingarrayByrecurrsion {
    public static boolean sortarray(int arr[],int idx){
        if(idx==arr.length-1){
            return true;
        }
        if(arr[idx]<arr[idx+1]){
            return sortarray(arr, idx+1);
        }
        else{
            return false;
        }
    } 
    public static void main(String[]args){
        int arr[]={1,3,7,9};
        System.out.println(sortarray(arr,0));
    }
}
