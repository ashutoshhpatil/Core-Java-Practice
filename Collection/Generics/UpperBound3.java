package Collection.Generics;
import java.util.*;

class Average{
    double calcAverage(List<? extends Number> list){

        double sum =0;
        if(list.isEmpty()){
            System.out.println("List is Empty");
            return 0;
        }

        for(Number num : list){
            sum += num.doubleValue();
        }
        return sum/list.size();
    }
}

public class UpperBound3 {
    public static void main(String[] args) {
        Average obj = new Average();

        List<Integer> integerList = new ArrayList<>();
        //obj.calcAverage(integerList);
        integerList.add(10);
        integerList.add(20);
        integerList.add(30);
        System.out.println("Integer Average: " + obj.calcAverage(integerList));


        List<Float> floatList = new ArrayList<>();
        floatList.add(10.5f);
        floatList.add(20.45f);
        System.out.println("Float Average: " + obj.calcAverage(floatList));


        List<Double> doubleList = new ArrayList<>();
        doubleList.add(100.5);
        doubleList.add(99.5);
        System.out.println("Double Average: " + obj.calcAverage(doubleList));
    }
}
