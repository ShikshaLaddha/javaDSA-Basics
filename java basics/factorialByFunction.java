public class factorialByFunction {
    public static int Factorial(int n){
        if(n==0||n==1){
            return 1;
        }
        int fact=1;
        while(n>1){
        fact=fact*n;
           n--;
        }
        return fact;
    }
    public static void main(String[] args){
    int n=4;
    int Fact=Factorial(n);
    System.out.println(Fact);
    }
}

