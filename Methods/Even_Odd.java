package Methods;

import java.util.Scanner;

public class Even_Odd {
   Scanner sc;

   public Even_Odd() {
      this.sc = new Scanner(System.in);
   }

   void Calc() {
      while(true) {
         int num = this.sc.nextInt();
         if (num % 2 == 0) {
            System.out.println("Even Number");
         } else {
            System.out.println("Odd Number");
         }
      }
   }
}
