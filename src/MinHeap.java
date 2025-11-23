import java.util.ArrayList;

public class MinHeap {

    private ArrayList<Integer> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    public void insertar(int valor) {
        heap.add(valor);
        upHeapify(heap.size() - 1);
    }

    private void upHeapify(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap.get(index) < heap.get(parent)) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    public Integer eliminarMin() {
        if (heap.isEmpty()) return null;
        int min = heap.get(0);
        int lastIndex = heap.size() - 1;
        if (lastIndex == 0) {
            heap.remove(lastIndex);
            return min;
        }
        heap.set(0, heap.get(lastIndex));
        heap.remove(lastIndex);
        downHeapify(0);
        return min;
    }

    private void downHeapify(int index) {
        int n = heap.size();
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < n && heap.get(left) < heap.get(smallest)) smallest = left;
            if (right < n && heap.get(right) < heap.get(smallest)) smallest = right;

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        int tmp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, tmp);
    }

    public Integer peek() {
        if (heap.isEmpty()) return null;
        return heap.get(0);
    }

    public void heapify(ArrayList<Integer> arr) {
        heap = new ArrayList<>(arr);
        for (int i = heap.size() / 2 - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    public void imprimirHeap() {
        System.out.println(heap);
    }
}
