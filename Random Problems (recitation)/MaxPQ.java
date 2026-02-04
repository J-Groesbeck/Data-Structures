import java.util.ArrayList;

public class MaxPQ {
    // We'll be using an arraylist to handle resizing automatically
    private ArrayList<Integer> heap;

    // Constructor for empty heap
    public MaxPQ() {
        heap = new ArrayList<Integer>();
        heap.add(0); // We ignore index 0, just add a dummy value
    }

    // Constructor for preexisting arraylist (might not be heap yet)
    public MaxPQ(ArrayList<Integer> h) {
        heap = h;
        heap.add(0, 0); // We ignore index 0, just add a dummy value at the beginning
    }

    public int size() {
        // Index 0 is ignored, so the actual number of elements is 1 less
        return heap.size() - 1;
    }

    public int peek() {
        return heap.get(1);
    }

    public void swap(int i1, int i2) {
        int temp = heap.get(i1);
        heap.set(i1, heap.get(i2));
        heap.set(i2, temp);
    }

    public void insert(int n) {
        heap.add(n);
        swim(size());
    }

    private void swim(int index) {
        while (index > 1 && heap.get(index/2) < heap.get(index)) {
            swap(index/2, index);
            index /= 2;
        }
    }
}
