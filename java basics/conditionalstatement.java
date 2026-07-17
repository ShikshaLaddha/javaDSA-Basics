import java.util.*;
public class conditionalstatement {
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      int age = sc.nextInt();

        if(age>=18){
            System.out.println("She/He is an adult");
        }
        else{
            System.out.println("She/He is not an adult");
        }
    }
}
