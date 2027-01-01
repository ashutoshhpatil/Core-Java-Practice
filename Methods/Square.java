package Methods;

import java.util.Scanner;

public class Square {
   Scanner sc;
   int num;

   public Square() {
      this.sc = new Scanner(System.in);
      this.num = this.sc.nextInt();
   }

   void calc() {
      int square = this.num * this.num;
      System.out.println("The Square is:" + square);
   }
}
