package Collection.Generics;
import java.util.*;
class A1{

}

class A2 extends A1{

}

class A3 extends  A1{

}
class A4 extends A3{

}

public class LowerBoundDemo {
    void testLower(List<? super A3> list){}

    public static void main(String[] args) {
        List<A1> a1List =  new ArrayList<>();
        a1List.add(new A1());

        List<A2> a2List = new ArrayList<>();
        a2List.add(new A2());

        List<A3> a3List = new ArrayList<>();
        a3List.add(new A3());

        List<A4> a4List = new ArrayList<>();
        a4List.add(new A4());

        LowerBoundDemo lower = new LowerBoundDemo();
        lower.testLower(a1List);     //Allowed as it is the parent class
        //lower.testLower(a2List);   // Not Allowed as it is not the parent class of A3
        lower.testLower(a3List);     // Allowed as it is the class
       // lower.testLower(a4List);   // Not Allowed as it is the child class of A3 and we used super not extends
    }
}
