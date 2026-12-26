package Concepts;

class Employee{
    String name;
    Employee friend;

    Employee(String name){
        this.name = name;
    }

    void display(){
        System.out.println("Name :" +name);
    }
}

public class IslandOfIsolationGC {
    public static void main(String[] args) {
        Employee e1 = new Employee("Rahul");
        Employee e2 = new Employee("Amit");

        e1.friend = e2;
        e2.friend= e1;

        System.out.println(e1.name + " is friend of " + e1.friend.name);
        System.out.println(e2.name + " is friend of " + e2.friend.name);

        /// Removing external references
        e1 = null;
        e2 = null;

        System.gc();   /// requests GC to perform Garbage Collection

        System.out.println("Eligible for GC : Only Circular reference exists");

        /// Both objects are now eligible for GC
    }
}
