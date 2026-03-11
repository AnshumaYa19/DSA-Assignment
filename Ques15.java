public class Ques15 {
    public static void reverseArray(int arr[]) {
        int low = 0;
        int high = arr.length - 1;
        while (low < high) {
            int temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;
            low++;
            high--;
        }
    }

    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + ",");
        }
    }

    public static void main(String args[]) {
        int arr[] = { 5, 4, 3, 2, 1 };
        reverseArray(arr);
        printArray(arr);
    }
}
