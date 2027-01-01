package Methods;

import java.util.Scanner;

public class Number {
   Scanner sc;

   public Number() {
      this.sc = new Scanner(System.in);
   }

   void calc() {
      int num1 = this.sc.nextInt();
      int num2 = this.sc.nextInt();
      int max = 0;
      if (num1 > num2) {
         max = num1;
      } else {
         max = num2;
      }

      System.out.println("The Largest number is:" + max);
   }
}
