package Operators;

public class PercentageCalculator {
   int mark1;
   int mark2;
   int mark3;
   int totalMarks;
   double percentage;

   void markDetails(int mark1, int mark2, int mark3) {
      this.mark1 = mark1;
      this.mark2 = mark2;
      this.mark3 = mark3;
      this.totalMarks = mark1 + mark2 + mark3;
   }

   void calcpercentage() {
      this.percentage = (double)this.totalMarks / (double)300.0F * (double)100.0F;
   }

   void dispDetails() {
      System.out.println("Maths " + this.mark1);
      System.out.println("English " + this.mark2);
      System.out.println("Science " + this.mark3);
      System.out.println("Total Marks " + this.totalMarks);
      System.out.println("Percentage " + this.percentage);
   }

   public static void main(String[] args) {
      PercentageCalculator pc = new PercentageCalculator();
      pc.markDetails(65, 85, 95);
      pc.calcpercentage();
      pc.dispDetails();
   }
}
