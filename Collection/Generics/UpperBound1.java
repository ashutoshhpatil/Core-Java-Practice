package Collection.Generics;
import java.util.*;
class Calculus{

     double calculateSum(List<? extends Number> list){
         double sum = 0;
         for(Number num : list){
             sum += num.doubleValue();
         }
         return sum;
    }
}

public class UpperBound1 {
    public static void main(String[] args) {
        Calculus obj = new Calculus();

        List<Integer>  integerList = new ArrayList<>();
        integerList.add(10);
        integerList.add(20);
        integerList.add(30);
        System.out.println("Integer: "+obj.calculateSum(integerList));


        List<Float> floatList = new ArrayList<>();
        floatList.add(10.5f);
        floatList.add(20.45f);
        System.out.println("Float: "+obj.calculateSum(floatList));


        List<Double> doubleList = new ArrayList<>();
        doubleList.add(100.5);
        doubleList.add(99.5);
        System.out.println("Double: "+obj.calculateSum(doubleList));
    }
}
