package Collection.Generics;

import java.util.ArrayList;
import java.util.List;

class B1{

}

class B2 extends  B1{

}

class B3 extends B2{

}

class B4 extends B3{

}

public class UpperBoundConcept {

    public void test(List<? extends B2 > list){

    }

    public static void main(String[] args) {

        UpperBoundConcept obj = new UpperBoundConcept();
        List<B1> b1List = new ArrayList<>();
        b1List.add(new B1());
        b1List.add(new B1());
        b1List.add(new B1());

        List<B2> b2List = new ArrayList<>();
        b2List.add(new B2());
        b2List.add(new B2());
        b2List.add(new B2());


        List<B3> b3List = new ArrayList<>();
        b3List.add(new B3());
        b3List.add(new B3());
        b3List.add(new B3());

        // obj.test(b1List);  Not allowed because in upperbound extending class and its child are allowed only
        obj.test(b2List);
        obj.test(b3List);







    }
}
