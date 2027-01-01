package Methods;

public class Even_Count {
   int[] arr = new int[]{5, 8, 9, 2, 4, 8, 6, 1, 3, 2, 6, 4, 4};
   int n;
   int count;

   public Even_Count() {
      this.n = this.arr.length;
      this.count = 0;
   }

   void calc() {
      for(int i = 0; i < this.n; ++i) {
         if (this.arr[i] % 2 == 0) {
            ++this.count;
         }
      }

      System.out.println(this.count);
   }
}
