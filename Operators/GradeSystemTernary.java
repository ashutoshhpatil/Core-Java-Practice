package Operators;

public class GradeSystemTernary {
   int marks;

   void getDetails() {
      String result = this.marks > 75 ? "A" : (this.marks > 60 ? "B" : (this.marks > 30 ? "C" : "Fail"));
      System.out.println("Obtained Grade: " + result);
   }

   public static void main(String[] args) {
      GradeSystemTernary gr = new GradeSystemTernary();
      gr.marks = 15;
      gr.getDetails();
   }
}
