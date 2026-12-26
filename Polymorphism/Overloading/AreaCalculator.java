package Polymorphism.Overloading;

public class AreaCalculator {
   String shape;
   double actualArea;

   void area(double side) {
      this.shape = "Square";
      this.actualArea = side * side;
      System.out.println("Shape: " + this.shape);
      System.out.println("Side: " + side);
      System.out.println("Area of: " + this.shape + " is " + this.actualArea);
   }

   void area(double length, double breadth) {
      this.actualArea = length * breadth;
      System.out.println("Shape: " + (this.shape = "Rectangle"));
      System.out.println("Length: " + length);
      System.out.println("Breadth: " + breadth);
      System.out.println("Area of: " + this.shape + " is " + this.actualArea);
   }

   void area(double radius, char Shape) {
      this.shape = Character.toString(Shape);
      this.actualArea = 3.14 * radius * radius;
      System.out.println("Shape: " + this.shape);
      System.out.println("Radius: " + radius);
      System.out.println("Area of: " + this.shape + " is " + this.actualArea);
   }

   void area(int base, int height) {
      this.shape = "Triangle";
      this.actualArea = (double)0.5F * (double)base * (double)height;
      System.out.println("Shape: " + this.shape);
      System.out.println("Base: " + base);
      System.out.println("Height: " + height);
      System.out.println("Area of: " + this.shape + " is " + this.actualArea);
   }

   public static void main(String[] args) {
      AreaCalculator obj = new AreaCalculator();
      obj.area(12.4);
      System.out.println("-------------------------");
      obj.area((double)10.5F, (double)20.0F);
      System.out.println("-------------------------");
      obj.area(10, 2);
      System.out.println("-------------------------");
      obj.area((double)20.5F, 'c');
   }
}
