package Concepts;

public class SystemGC {
    public static void main(String[] args) {

        String name = "Ashutosh";
        System.out.println(name);

        name = null;

        System.gc();

        System.out.println(name);

        /*
           public static void gc(){
                 Runtime.getRuntime.gc();
           }
         */
    }
}
