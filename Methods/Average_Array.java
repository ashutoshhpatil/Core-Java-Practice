package Methods;

public class Average_Array {
   int[] arr = new int[]{5, 6, 9, 8, 7, 6, 3, 2, 4, 1, 2};
   int n;
   float avg;
   int sum;

   public Average_Array() {
      this.n = this.arr.length;
      this.avg = 0.0F;
      this.sum = 0;
   }

   void Average() {
      for(int i = 0; i < this.n; ++i) {
         this.sum += this.arr[i];
         this.avg = (float)(this.sum / this.n);
      }

      System.out.println("The Average is:" + this.avg);
   }
}
