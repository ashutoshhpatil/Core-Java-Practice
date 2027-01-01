package Methods.Assignment1;

public class BillingSystem {
   String customerName;
   String productName;
   int quantity;
   int price;
   int totalBill;

   void productDetails(String customerName, String productName) {
      this.customerName = customerName;
      this.productName = productName;
   }

   int getPrice() {
      if (this.productName.equalsIgnoreCase("Wheat")) {
         this.price = 50;
      } else if (this.productName.equalsIgnoreCase("Rice")) {
         this.price = 40;
      } else if (this.productName.equalsIgnoreCase("Jowar")) {
         this.price = 35;
      } else if (this.productName.equalsIgnoreCase("Sprouts")) {
         this.price = 150;
      } else {
         System.out.println("Product Not Available");
      }

      return this.price;
   }

   int calculateBill(int quantity) {
      this.quantity = quantity;
      this.totalBill = this.price * quantity;
      return this.totalBill;
   }

   void dispDetails() {
      System.out.println("Customer Name: " + this.customerName);
      System.out.println("Product Name " + this.productName);
      System.out.println("Price/Kg : " + this.price);
      System.out.println("Quantity: " + this.quantity);
   }

   public static void main(String[] args) {
      BillingSystem billingSystem = new BillingSystem();
      billingSystem.productDetails("Ashutosh", "rice");
      billingSystem.getPrice();
      billingSystem.calculateBill(15);
      billingSystem.dispDetails();
      System.out.println("Toatl Bill: " + billingSystem.totalBill);
   }
}
