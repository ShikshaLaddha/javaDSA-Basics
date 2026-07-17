public class primeORnot {
    public static boolean is_prime(int n){
        boolean is_prime=true;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                is_prime=false;
                break;
            }
        }
        return is_prime;
    }
    public static void PrimesInRange(int n){
        for(int i=2;i<=n;i++){
        if(is_prime(i)){
            System.out.print(i+" " );
           }
        }
        System.out.println();
    }
    public static void main(String[] args)
    {
    PrimesInRange(30);
    }
}
 