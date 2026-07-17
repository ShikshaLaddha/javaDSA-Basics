import java.util.*;
public class functionBasics {
    public static void printHelloworld(){
        System.out.println("Hello World");
        System.out.println("Hello World");
        System.out.println("Hello World");
    }

    public static int calculatesum(int num1 , int num2){//parameter or formal parameters
        int sum = num1+num2;
        return sum;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a= sc.nextInt();
        int b= sc.nextInt();
        int sum=calculatesum(a, b);//arguments or actual parameter
        System.out.println("sum is: " + sum);
    }
}
