package Operators;

public class TicketPricingTernary {
   int age;
   double ticketPrice;
   double totalPrice;

   void getInfo() {
      this.totalPrice = this.age <= 12 ? this.ticketPrice - (double)0.5F * this.ticketPrice : (this.age > 12 && this.age <= 60 ? this.ticketPrice : (this.age > 60 && this.age < 80 ? this.ticketPrice - 0.3 * this.ticketPrice : (this.age >= 80 ? (double)0.0F : (double)0.0F)));
      System.out.println("Age: " + this.age + " ,Ticket Price " + this.totalPrice);
   }

   public static void main(String[] args) {
      TicketPricingTernary obj = new TicketPricingTernary();
      obj.age = 61;
      obj.ticketPrice = (double)1250.0F;
      obj.getInfo();
   }
}
