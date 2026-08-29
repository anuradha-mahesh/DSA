import java.util.Arrays;

public class Main {

    public static void quickSort(int[] arr, int low, int high) {

        if (low >= high) {
            return;
        }

        int pivot = partition(arr, low, high);

        quickSort(arr, low, pivot - 1);
        quickSort(arr, pivot + 1, high);
    }

    public static int partition(int[] arr, int low, int high) {

        int pivot = arr[low];

        int i = low;
        int j = high;

        while (i < j) {

            // Find element greater than pivot
            while (arr[i] <= pivot && i <= high - 1) {
                i++;
            }

            // Find element smaller than or equal to pivot
            while (arr[j] > pivot && j >= low + 1) {
                j--;
            }

            // Swap wrong elements
            if (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Put pivot in its correct position
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        return j;
    }

    public static void main(String[] args) {

        int[] arr = {2, 34, 27, 3, 92, 134, 1};

        quickSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}
