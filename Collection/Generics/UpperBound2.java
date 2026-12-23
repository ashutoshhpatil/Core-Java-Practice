package Collection.Generics;
import java.util.*;
class Maximum{
    double maxElement(List<? extends Number> list){
        double maxElement = 0;

        for(Number num : list){
            if(num.doubleValue()>maxElement){
                maxElement = num.doubleValue();
            }
        }
        return maxElement;
    }
}

public class UpperBound2 {
    public static void main(String[] args) {

        Maximum obj = new Maximum();

        List<Integer>  integerList = new ArrayList<>();
        integerList.add(10);
        integerList.add(20);
        integerList.add(30);
        System.out.println("Max Integer: "+obj.maxElement(integerList));


        List<Float> floatList = new ArrayList<>();
        floatList.add(10.5f);
        floatList.add(20.45f);
        floatList.add(45.5f);
        System.out.println("Max Float: "+obj. maxElement(floatList));


        List<Double> doubleList = new ArrayList<>();
        doubleList.add(100.5);
        doubleList.add(99.5);
        doubleList.add(85.24);
        System.out.println("Max Double: "+obj.maxElement(doubleList));
    }
}
