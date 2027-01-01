package Methods.Assignment1;

public class MobileRecharge {
   String customerName;
   String mobileNumber;
   String rechargePlan;
   int planAmount;
   double finalAmount;
   double GSTAmount;

   void setCustomerDetails(String customerName, String mobileNumber) {
      this.customerName = customerName;
      this.mobileNumber = mobileNumber;
   }

   int getPlanAmount(String rechargePlan) {
      this.rechargePlan = rechargePlan;
      if (rechargePlan.equalsIgnoreCase("Basic")) {
         this.planAmount = 299;
      } else if (rechargePlan.equalsIgnoreCase("Standard")) {
         this.planAmount = 399;
      } else if (rechargePlan.equalsIgnoreCase("Premium")) {
         this.planAmount = 599;
      } else if (rechargePlan.equalsIgnoreCase("Unlimited")) {
         this.planAmount = 999;
      } else {
         System.out.println("Plan Unavailable");
      }

      return this.planAmount;
   }

   double calcFinalAmount(double gstRate) {
      this.GSTAmount = (double)this.planAmount * gstRate / (double)100.0F;
      this.finalAmount = this.GSTAmount + (double)this.planAmount;
      return this.finalAmount;
   }

   void dispDetails() {
      System.out.println("Customer Name: " + this.customerName);
      System.out.println("Mobile Number: " + this.mobileNumber);
      System.out.println("Recharge Plan: " + this.rechargePlan);
      System.out.println("Plan Amount: " + this.planAmount);
   }

   public static void main(String[] args) {
      MobileRecharge mobileRecharge = new MobileRecharge();
      mobileRecharge.setCustomerDetails("Ashutosh", "932246xxxx");
      mobileRecharge.getPlanAmount("Unlimited");
      mobileRecharge.calcFinalAmount(5.6);
      mobileRecharge.dispDetails();
      System.out.println("Final Amount: " + mobileRecharge.finalAmount);
   }
}
