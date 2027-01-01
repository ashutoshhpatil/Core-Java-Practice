package Methods;

public class Max_Array {
   int[] arr = new int[]{45, 66, 98, 32, 68, 78, 102, 43};
   int n;
   int min;

   public Max_Array() {
      this.n = this.arr.length;
      this.min = this.arr[0];
   }

   int Max() {
      for(int i = 0; i < this.n; ++i) {
         if (this.arr[i] < this.min) {
            this.min = this.arr[i];
         }
      }

      System.out.println(this.min);
      return this.min;
   }
}
