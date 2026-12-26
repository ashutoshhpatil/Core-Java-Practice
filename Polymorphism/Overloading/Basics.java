package Polymorphism.Overloading;

public class Basics {
   public void m1(int a) {
      System.out.println("int-arg method");
   }

   public void m1(int... a) {
      System.out.println("Var-arg Method");
   }

   public void m1(float a) {
      System.out.println(" float-arg method");
   }

   public void m1(double a) {
      System.out.println("double-arg method");
   }

   public void m1(String a) {
      System.out.println("String-arg method");
   }

   public static void main(String[] args) {
      Basics obj = new Basics();
      obj.m1(10);
      obj.m1(10.5F);
      obj.m1((double)10.5F);
      obj.m1(97);
      obj.m1();
      obj.m1(10, 20, 30);
      obj.m1(11);
   }
}
