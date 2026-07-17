public class sumOffirstNnos {
    public static int sumofN(int n){
        if(n==11){
            return 0;
        }
        int sum=0;
        sum+=n;
        return sum+sumofN(n+1);
    }
    public static void main(String[]args){
        int n=1;
        int result=sumofN(1);
        System.out.println(result);
    }
}
