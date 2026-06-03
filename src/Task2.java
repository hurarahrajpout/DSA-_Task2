import java.util.Scanner;
public class Task2 {
    static void heapify(int arr[], int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest])
            largest = left;

        if (right < n && arr[right] > arr[largest])
            largest = right;

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    static void buildMaxHeap(int arr[], int n) {
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }

    static void heapSort(int arr[]) {
        int n = arr.length;

        buildMaxHeap(arr, n);

        for (int i = n - 1; i >= 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    static int deleteRoot(int arr[], int n) {
        if (n <= 0) {
            System.out.println("Heap is empty!");
            return n;
        }

        arr[0] = arr[n - 1];
        n--;

        heapify(arr, n, 0);
        return n;
    }

    static void displayArray(int arr[], int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of delivery times for Max Heap: ");
        int n = sc.nextInt();

        int[] deliveryTimes = new int[n];

        System.out.println("Enter delivery times:");
        for (int i = 0; i < n; i++) {
            deliveryTimes[i] = sc.nextInt();
        }

        buildMaxHeap(deliveryTimes, n);

        System.out.println("Max Heap:");
        displayArray(deliveryTimes, n);

        n = deleteRoot(deliveryTimes, n);

        System.out.println("Max Heap after deleting root:");
        displayArray(deliveryTimes, n);

        System.out.print("\nEnter number of delivery times to sort: ");
        int m = sc.nextInt();

        int[] timesToSort = new int[m];

        System.out.println("Enter delivery times to sort:");
        for (int i = 0; i < m; i++) {
            timesToSort[i] = sc.nextInt();
        }
        heapSort(timesToSort);

        System.out.println("Delivery times after Heap Sort (Ascending):");
        displayArray(timesToSort, m);
    }
}