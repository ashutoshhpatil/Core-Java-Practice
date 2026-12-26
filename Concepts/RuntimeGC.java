package Concepts;

public class RuntimeGC {
    public static void main(String[] args) {

        String name = "Ashutosh";
        name = null;


        Runtime rt = Runtime.getRuntime(); /// calling Runtime object  grtRuntime returns the current object

        rt.gc();    /// requesting JVM to run GC

        System.out.println(name);

    }
}
