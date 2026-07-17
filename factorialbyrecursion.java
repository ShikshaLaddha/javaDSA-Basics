public class factorialbyrecursion {
    public static void factorial(int i,int n,int fact){
        if(n==0){
            System.out.println(1);
            return;
        }
        if(i==n){
            fact*=n;
            System.out.println(fact);
            return;
        }
        fact*=i;
        factorial(i+1, n, fact);
    }
    public static void main(String[]args){
        factorial(1,6,1);
    }
}
