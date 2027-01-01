package Methods;

import java.util.Scanner;

public class CheckNum {
   Scanner sc;
   int num;

   public CheckNum() {
      this.sc = new Scanner(System.in);
      this.num = this.sc.nextInt();
   }

   void calc() {
      if (this.num > 0) {
         System.out.println("Positive");
      } else if (this.num < 0) {
         System.out.println("Negative");
      } else {
         System.out.println("zero");
      }

   }
}
