import java.util.Arrays;

class MinHeap {
    int[] heap;
    int size;
    int capacity;

    MinHeap(int capacity) {
        this.capacity = capacity;
        heap = new int[capacity];
        size = 0;
    }

    // Get parent index
    int parent(int i) { return (i - 1) / 2; }

    // Insert element
    void insert(int value) {
        if (size == capacity) {
            System.out.println("Heap is full");
            return;
        }

        heap[size] = value;
        int i = size;
        size++;

        // Heapify Up
        while (i != 0 && heap[parent(i)] > heap[i]) {
            int temp = heap[i];
            heap[i] = heap[parent(i)];
            heap[parent(i)] = temp;
            i = parent(i);
        }
    }

    // Display heap
    void printHeap() {
        System.out.println(Arrays.toString(Arrays.copyOf(heap, size)));
    }
}

public class MinHeap11 {
    public static void main(String[] args) {

        MinHeap h = new MinHeap(10);

        h.insert(40);
        h.insert(20);
        h.insert(30);
        h.insert(10);
        h.insert(50);

        System.out.print("Min Heap: ");
        h.printHeap();
    }
}