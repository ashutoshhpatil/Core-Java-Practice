package Operators.Types;

public class Unary {
   public static void main(String[] args) {
      int a = 20;
      ++a;
      System.out.println("Pre Increment: " + a);
      int var10001 = a++;
      System.out.println("Post Increment: " + var10001);
      System.out.println(a);
      --a;
      System.out.println("Pre Decrement: " + a);
      var10001 = a--;
      System.out.println("Post Decrement: " + var10001);
   }
}
