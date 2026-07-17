//OR of factorialbyrecursion
public class factorial_recursion {
    public static int factorial(int n){
        if(n==0||n==1){
            return 1;
        }
        int fact_nm1=factorial(n-1);
        int fact_n=n*fact_nm1;
        return fact_n;
    }
    public static void main(String[]args){
    int ans=factorial(6);
    System.out.println(ans);
    }
}
