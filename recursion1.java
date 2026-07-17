public class recursion1 {
    public static void printnumber(int n){
        if(n==0){
            return;  //base
        }
        System.out.println(n); //print
        printnumber(n-1);   //recursion
    }
    public static void main(String[]args){
        int n=5;
        printnumber(n);
     }
}
