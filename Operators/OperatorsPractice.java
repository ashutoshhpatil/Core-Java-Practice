package Operators;

import java.util.Scanner;

public class OperatorsPractice {
   Scanner sc;
   String employyeName;
   double basicSalary;
   double hra;
   double da;
   int experience;
   double performanceRating;
   double healthInsurance;
   double grossSalary;
   double performanceBonus;
   double experienceBonus;
   double insuranceBonus;
   double taxAmount;
   double netSalary;
   double totalSalary;

   public OperatorsPractice() {
      this.sc = new Scanner(System.in);
   }

   void getDetails() {
      System.out.println("Employee Name: ");
      this.employyeName = this.sc.nextLine();
      System.out.println("Basic Pay: ");
      this.basicSalary = this.sc.nextDouble();
      System.out.println("Enter Experience: ");
      this.experience = this.sc.nextInt();
      System.out.println("Your Performance Rating: ");
      this.performanceRating = this.sc.nextDouble();
   }

   void hra() {
      this.hra = this.basicSalary > (double)75000.0F ? 0.1 * this.basicSalary : (this.basicSalary > (double)45000.0F ? 0.05 * this.basicSalary : (this.basicSalary > (double)15000.0F ? 0.02 * this.basicSalary : (double)0.0F));
   }

   void da() {
      this.da = this.basicSalary > (double)75000.0F ? 0.05 * this.basicSalary : (this.basicSalary > (double)50000.0F ? 0.03 * this.basicSalary : (this.basicSalary > (double)20000.0F ? 0.02 * this.basicSalary : (double)0.0F));
   }

   void grossSalary() {
      this.grossSalary = this.basicSalary + this.hra + this.da;
   }

   void performanceBonus() {
      this.performanceBonus = this.performanceRating > (double)4.5F ? 0.1 * this.grossSalary : (this.performanceRating >= (double)3.5F ? 0.05 * this.grossSalary : (this.performanceRating >= (double)2.5F ? 0.02 * this.grossSalary : (double)0.0F));
   }

   void experienceBonus() {
      this.experienceBonus = this.experience >= 10 ? 0.1 * this.grossSalary : (this.experience >= 5 ? 0.05 * this.grossSalary : (double)0.0F);
   }

   void healthInsurance() {
      this.insuranceBonus = this.basicSalary > (double)1500000.0F ? 0.1 * this.basicSalary : (this.basicSalary > (double)1000000.0F ? 0.05 * this.basicSalary : (this.basicSalary > (double)750000.0F ? 0.02 * this.basicSalary : (double)0.0F));
   }

   void taxonSalary() {
      this.totalSalary = this.grossSalary + this.performanceBonus + this.experienceBonus;
   }

   void taxCalculation() {
      this.taxAmount = this.totalSalary >= (double)2400000.0F ? this.totalSalary * 0.3 : (this.totalSalary > (double)1200000.0F && this.totalSalary < (double)2400000.0F ? this.totalSalary * 0.15 : (this.totalSalary > (double)800000.0F && this.totalSalary < (double)1200000.0F ? this.totalSalary * 0.08 : (double)0.0F));
   }

   void calculate() {
      System.out.println("Employee Name & Salary Statistics: ");
      System.out.println("Employee name: " + this.employyeName);
      System.out.println("Basic Pay: " + this.basicSalary);
      System.out.println("HRA : " + this.hra);
      System.out.println("DA: " + this.da);
      System.out.println("Gross Pay: " + this.grossSalary);
      System.out.println("Performance Bonus: " + this.performanceBonus);
      System.out.println("Experience Bonus : " + this.experienceBonus);
      System.out.println("Total Pay: " + this.totalSalary);
      System.out.println("Tax Amount : " + this.taxAmount);
      System.out.println("Insurance Amount : " + this.insuranceBonus);
      this.netSalary = this.grossSalary + this.performanceBonus + this.experienceBonus + this.insuranceBonus - this.taxAmount;
      System.out.println();
      System.out.println("Net Salary : " + this.netSalary);
   }

   public static void main(String[] args) {
      OperatorsPractice op = new OperatorsPractice();
      op.employyeName = "Ashutosh";
      op.basicSalary = (double)1560450.0F;
      op.experience = 6;
      op.performanceRating = 4.6;
      op.hra();
      op.da();
      op.grossSalary();
      op.performanceBonus();
      op.experienceBonus();
      op.healthInsurance();
      op.taxonSalary();
      op.taxCalculation();
      op.calculate();
   }
}
