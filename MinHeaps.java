
class MinHeap {

    private int[] heap;     // Array to store heap elements
    private int size;       // Current number of elements

    // Constructor
    public MinHeap(int capacity) {
        heap = new int[capacity];
        size = 0;
    }

    // Function to get parent index
    private int parent(int i) {
        return (i - 1) / 2;
    }

    // Function to get left child index
    private int left(int i) {
        return (2 * i) + 1;
    }

    // Function to get right child index
    private int right(int i) {
        return (2 * i) + 2;
    }

    // Insert element into heap
    public void insert(int value) {

        if (size == heap.length) {
            System.out.println("Heap is full!");
            return;
        }

        // Insert at end
        heap[size] = value;
        int current = size;
        size++;

        // Heapify up (for Min Heap)
        while (current > 0 && heap[current] < heap[parent(current)]) {

            int temp = heap[current];
            heap[current] = heap[parent(current)];
            heap[parent(current)] = temp;

            current = parent(current);
        }
    }

    // Delete minimum element (root)
    public int delete() {

        if (size == 0) {
            System.out.println("Heap is empty!");
            return -1;
        }

        int min = heap[0];

        // Replace root with last element
        heap[0] = heap[size - 1];
        size--;

        heapify(0);

        return min;
    }

    // Heapify (Top-down for Min Heap)
    private void heapify(int i) {

        int smallest = i;
        int l = left(i);
        int r = right(i);

        if (l < size && heap[l] < heap[smallest])
            smallest = l;

        if (r < size && heap[r] < heap[smallest])
            smallest = r;

        if (smallest != i) {

            int temp = heap[i];
            heap[i] = heap[smallest];
            heap[smallest] = temp;

            heapify(smallest);
        }
    }

    // Display heap elements
    public void display() {
        for (int i = 0; i < size; i++)
            System.out.print(heap[i] + " ");
        System.out.println();
    }
}

// Main class
public class MinHeaps {

    public static void main(String[] args) {

        // Create heap of capacity 10
        MinHeap heap = new MinHeap(10);

        // Insert elements
        heap.insert(50);
        heap.insert(30);
        heap.insert(40);
        heap.insert(10);
        heap.insert(5);
        heap.insert(20);

        System.out.println("Heap after insertion:");
        heap.display();

        // Delete minimum element
        int deleted = heap.delete();
        System.out.println("Deleted element: " + deleted);

        System.out.println("Heap after deletion:");
        heap.display();
    }
}

