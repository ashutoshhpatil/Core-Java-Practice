package Methods.Assignment1;

public class GymMembership {
   String gymName;
   String memberName;
   String memberID;
   int membershipFee;
   int membershipMonths;

   void getDetails() {
      System.out.println("Gym Name: " + this.gymName);
   }

   void setMemberDetails(String memberName, String memberID, int membershipMonths) {
      this.membershipMonths = membershipMonths;
      System.out.println("Member Name: " + memberName);
      System.out.println("Member ID " + memberID);
      System.out.println("Membership Months: " + membershipMonths);
   }

   int getMembershipFee() {
      this.membershipFee *= this.membershipMonths;
      System.out.println("Membership Fee " + this.membershipFee);
      return this.membershipFee;
   }

   int calculateDiscount(float discount) {
      this.membershipFee = this.membershipFee;
      this.membershipMonths = this.membershipMonths;
      if (this.membershipMonths > 5) {
         this.membershipFee -= (int)((float)this.membershipFee * discount);
         System.out.println("Discount " + (float)this.membershipFee * discount);
      }

      return this.membershipFee;
   }

   public static void main(String[] args) {
      GymMembership gymMembership = new GymMembership();
      gymMembership.gymName = "AP Fitness";
      gymMembership.membershipFee = 1000;
      gymMembership.getDetails();
      gymMembership.setMemberDetails("Raghav", "IR5648", 6);
      gymMembership.getMembershipFee();
      int finalFee = gymMembership.calculateDiscount(0.3F);
      System.out.println("Total Fee: " + finalFee);
   }
}
