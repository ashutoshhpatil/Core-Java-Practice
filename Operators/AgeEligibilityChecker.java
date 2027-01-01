package Operators;

public class AgeEligibilityChecker {
   int age;

   void info() {
      if (this.age <= 0) {
         System.out.println("Please enter correct age");
      } else if (this.age > 0 && this.age <= 18) {
         System.out.println("Teenager");
      } else if (this.age > 18 && this.age <= 45) {
         System.out.println("Young");
      } else if (this.age > 45 && this.age <= 150) {
         System.out.println("Adult");
      } else if (this.age > 150) {
         System.out.println("Bhagwan");
      } else {
         System.out.println("Invalid");
      }

   }

   public static void main(String[] args) {
      AgeEligibilityChecker obj = new AgeEligibilityChecker();
      obj.age = 160;
      System.out.println("Age: " + obj.age);
      obj.info();
   }
}
