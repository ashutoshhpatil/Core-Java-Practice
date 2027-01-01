package Methods;

public class Sum_Array {
   int[] arr = new int[]{8, 6, 7, 5, 1, 2, 4, 3, 9};
   int n;
   int sum;

   public Sum_Array() {
      this.n = this.arr.length;
      this.sum = 0;
   }

   void Add() {
      for(int i = 0; i < this.n; ++i) {
         this.sum += this.arr[i];
      }

      System.out.println("The Sum of the array is:" + this.sum);
   }
}
