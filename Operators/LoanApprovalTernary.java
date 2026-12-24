package Operators;

public class LoanApprovalTernary {
   int creditScore;
   double annualIncome;

   void getInfo() {
      String loanStatus = this.creditScore > 850 ? "Approved" : (this.creditScore >= 650 && this.annualIncome >= (double)500000.0F ? "Approved with Conditions" : (this.creditScore >= 550 && this.annualIncome >= (double)300000.0F ? "Under Review" : "Rejected"));
      System.out.println("Loan Status: " + loanStatus);
   }

   public static void main(String[] args) {
      LoanApprovalTernary loan = new LoanApprovalTernary();
      loan.creditScore = 950;
      System.out.println("Credit Score: " + loan.creditScore);
      loan.annualIncome = (double)450000.0F;
      System.out.println("Annaul Income: " + loan.annualIncome);
      loan.getInfo();
   }
}
