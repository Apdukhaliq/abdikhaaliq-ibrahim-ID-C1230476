import java.util.Arrays;
import java.util.EmptyStackException;

public class ArrayStack {
    public static void main(String[] args) {

        // Create an object of the class
        StorageBox<Integer> sanduuq = new StorageBox<>();

        // Add items (push)
        sanduuq.addElement(100);
        sanduuq.addElement(200);
        sanduuq.addElement(300);

        // Show all
        sanduuq.showAll();

        // Read top element (peek)
        System.out.println("Top item: " + sanduuq.readTop());

        // Remove one (pop)
        System.out.println("Removed item: " + sanduuq.removeElement());

        // Show after removing
        sanduuq.showAll();

        // Add more
        sanduuq.addElement(40);
        sanduuq.addElement(50);

        // Show again
        sanduuq.showAll();

        // Show current size
        System.out.println("Total items now: " + sanduuq.getCount());

        // Check if empty
        System.out.println("Is the box empty? " + sanduuq.isBoxEmpty());
    }
}


class StorageBox<T> {
    private static final int INITIAL_CAPACITY = 3;
    private int index;
    private T[] items;

    // No-arg constructor
    StorageBox() {
        this(INITIAL_CAPACITY);
    }

    // Constructor with size
    StorageBox(int startSize) {
        index = 0;
        items = (T[]) new Object[startSize];
    }

    // getCount method
    public int getCount() {
        return index;
    }

    // addElement (push)
    public void addElement(T value) {
        if (getCount() == items.length)
            increaseSize();
        items[index] = value;
        index++;
    }

    // removeElement (pop)
    public T removeElement() {
        if (isBoxEmpty())
            throw new EmptyStackException();
        else {
            T last = items[--index];
            items[index] = null;
            return last;
        }
    }

    // readTop (peek)
    public T readTop() {
        if (isBoxEmpty())
            throw new EmptyStackException();
        else
            return items[index - 1];
    }

    // isBoxEmpty (isEmpty)
    public boolean isBoxEmpty() {
        return index == 0;
    }

    // increaseSize (Expand)
    public void increaseSize() {
        items = Arrays.copyOf(items, items.length * 2);
    }

    // showAll (display)
    public void showAll() {
        if (isBoxEmpty())
            throw new EmptyStackException();
        else {
            System.out.println("Items inside the box:");
            for (int i = 0; i < index; i++)
                System.out.print(items[i] + " ");
            System.out.println();
        }
    }
}
