package Collection;


class CustomArrayList<T> {

    private Object[] arr;
    private int size;

    // Constructor
    CustomArrayList() {
        arr = new Object[5];
        size = 0;
    }

    // Add element
    public void add(T element) {

        if (size == arr.length) {
            grow();
        }

        arr[size] = element;
        size++;
    }

    // Increase capacity
    private void grow() {

        int newCapacity = arr.length * 2;

        Object[] newArr = new Object[newCapacity];

        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }

        arr = newArr;

        System.out.println("Array capacity increased to: "
                + newCapacity);
    }

    // Get element using index
    @SuppressWarnings("unchecked")
    public T get(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Invalid index: " + index);
        }

        return (T) arr[index];
    }

    // Remove element using index
    @SuppressWarnings("unchecked")
    public T remove(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Invalid index: " + index);
        }

        T removedElement = (T) arr[index];

        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }

        arr[size - 1] = null;
        size--;

        return removedElement;
    }

    // Return actual size
    public int size() {
        return size;
    }

    // Return capacity
    public int capacity() {
        return arr.length;
    }

    // Check whether list is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Display elements
    public void display() {

        System.out.print("[");

        for (int i = 0; i < size; i++) {

            System.out.print(arr[i]);

            if (i < size - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}


public class CustomArrayListDemo {

    public static void main(String[] args) {

        CustomArrayList<Integer> list =
                new CustomArrayList<>();

        // Adding elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        System.out.println("Original List:");
        list.display();

        System.out.println("Size: " + list.size());
        System.out.println("Capacity: " + list.capacity());

        // Adding sixth element
        list.add(60);

        System.out.println("\nAfter adding 60:");
        list.display();

        System.out.println("Size: " + list.size());
        System.out.println("Capacity: " + list.capacity());

        // Get element
        System.out.println("\nElement at index 2: "
                + list.get(2));

        // Remove element
        System.out.println("\nRemoved: "
                + list.remove(1));

        System.out.println("After removing:");
        list.display();

        // Check empty
        System.out.println("Is Empty: " + list.isEmpty());
    }
}

