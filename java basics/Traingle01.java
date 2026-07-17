import java.util.*;
public class Traingle01 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a=1;
        for(int i=1;i<=n;i++){
            int a1=a;
            for(int j=1;j<=i;j++){
               System.out.print(a1+" ");
               if(a1==1){
                a1=0;
               } 
            else{
                a1=1;
               }
            }
            if(a==1){
                a=0;
               }
            else{
                a=1;
               }
            System.out.print("\n");
        }
    }
}
