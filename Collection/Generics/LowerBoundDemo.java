package Collection.Generics;

import java.util.*;

class Course {

}

class Programming extends Course{

}

class JavaCourse extends Programming{

}

class PythonCourse extends Programming{

}

public class LowerBoundDemo{
    void registerCourse(List<? super Programming> list){
        list.add(new JavaCourse());
        list.add(new Programming());
        list.add(new PythonCourse());
    }

    public static void main(String[] args) {
        LowerBoundDemo obj = new LowerBoundDemo();
        List<Course> l = new ArrayList<>();
        List<Programming> l1 = new ArrayList<>();
        List<JavaCourse> l2 = new ArrayList<>();
        List<PythonCourse> l3 = new ArrayList<>();

        obj.registerCourse(l);
        obj.registerCourse(l1);
//        obj.registerCourse(l2);
//        obj.registerCourse(l3);  /// These two are not allowed as these are child classes of Programming
    }

}
