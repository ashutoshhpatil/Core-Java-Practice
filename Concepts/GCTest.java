package Concepts;

public class GCTest {
    String objRef;

    GCTest(String objRef){
        this.objRef= objRef;
    }

    public static void main(String[] args) {
        GCTest t1 = new GCTest("T1");
        GCTest t2 = new GCTest("T2");

        t1 = t2;

        System.gc();
    }

     protected void finalize() throws Throwable{
        System.out.println("Object previously referenced by "+ this.objRef +
                " is successfully garbage collected.");
    }
}
