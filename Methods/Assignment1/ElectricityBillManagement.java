package Methods.Assignment1;

public class ElectricityBillManagement {
   String customerName;
   int meterNumber;
   int unitsConsumed;
   int ratePerUnit;
   int totalBill;

   void setCustomerDetails(String customerName, int meterNumber) {
      this.customerName = customerName;
      this.meterNumber = meterNumber;
   }

   int getUnitsConsumed() {
      this.unitsConsumed = this.unitsConsumed;
      return this.unitsConsumed;
   }

   int calculateBill(int ratePerUnit) {
      this.ratePerUnit = ratePerUnit;
      this.totalBill = this.unitsConsumed * ratePerUnit;
      return this.totalBill;
   }

   void displayDetails() {
      System.out.println("Customer Name: " + this.customerName);
      System.out.println("Meter Number: " + this.meterNumber);
      System.out.println("No of Units: " + this.unitsConsumed);
      System.out.println("Total Bill: " + this.totalBill);
   }

   public static void main(String[] args) {
      ElectricityBillManagement obj = new ElectricityBillManagement();
      obj.unitsConsumed = 25;
      obj.setCustomerDetails("Manisha", 122124);
      obj.getUnitsConsumed();
      System.out.println(obj.calculateBill(10));
      obj.displayDetails();
   }
}
