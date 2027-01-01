package Methods;

public class Vowel_Count {
   String str = "Hello From TekupSkills Training";
   int count = 0;

   void validcount() {
      for(int i = 0; i < this.str.length(); ++i) {
         char ch = Character.toLowerCase(this.str.charAt(i));
         if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            ++this.count;
         }
      }

      System.out.println(this.count);
   }
}
