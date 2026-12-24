package Operators;

import java.util.Scanner;

public class SimpleCalculator {
   Scanner sc;
   int var1;
   int var2;

   public SimpleCalculator() {
      this.sc = new Scanner(System.in);
      this.var1 = this.sc.nextInt();
      this.var2 = this.sc.nextInt();
   }

   void addition() {
      int result1 = this.var1 + this.var2;
      System.out.println("Addition: " + result1);
   }

   void subtraction() {
      int result2 = Math.abs(this.var1 - this.var2);
      System.out.println("Subtraction: " + result2);
   }

   void multiplication() {
      int result3 = this.var1 * this.var2;
      System.out.println("Multiplication: " + result3);
   }

   void division() {
      int result4;
      if (this.var1 > this.var2) {
         result4 = this.var1 / this.var2;
      } else {
         result4 = this.var2 / this.var1;
      }

      System.out.println("Division: " + result4);
   }

   void modulo() {
      int result5 = this.var1 % this.var2;
      System.out.println("Remainder: " + result5);
   }

   public static void main(String[] args) {
      SimpleCalculator simpleCalculator = new SimpleCalculator();
      simpleCalculator.addition();
      simpleCalculator.subtraction();
      simpleCalculator.multiplication();
      simpleCalculator.division();
      simpleCalculator.modulo();
   }
}
