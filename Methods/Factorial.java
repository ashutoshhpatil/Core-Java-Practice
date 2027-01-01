package Methods;

import java.util.Scanner;

public class Factorial {
   Scanner sc;
   int n;
   int fact;

   public Factorial() {
      this.sc = new Scanner(System.in);
      this.n = this.sc.nextInt();
      this.fact = 1;
   }

   void Calc() {
      for(int i = 1; i <= this.n; ++i) {
         this.fact *= i;
      }

      System.out.println(this.fact);
   }
}
