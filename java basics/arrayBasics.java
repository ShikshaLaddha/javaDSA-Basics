import java.util.Scanner;

public class arrayBasics {
   public arrayBasics() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      int var2 = var1.nextInt();
      int[] var3 = new int[var2];

      int var4;
      for(var4 = 0; var4 < var2; ++var4) {
         var3[var4] = var1.nextInt();
      }

      for(var4 = 0; var4 < var2; ++var4) {
         System.out.println(var3[var4]);
      }

   }
}