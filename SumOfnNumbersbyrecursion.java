public class SumOfnNumbersbyrecursion {
    public static void sumofnnaturalnumbers(int i,int n,int sum){
        if(i==n){
            sum+=i;
            System.out.println(sum);
            return;
        }
        sum+=i;
        sumofnnaturalnumbers(i+1,n,sum);
    }
    public static void main(String[]args){
    int n=10;
    sumofnnaturalnumbers(1,10,0);  
    }
}
