public class Ques20 {
    public static void rotateKSteps(int arr[], int k) {
        int st = 0;
        int end = arr.length - 1;
        // reverse whole array
        while (st < end) {
            int temp = arr[st];
            arr[st] = arr[end];
            arr[end] = temp;
            st++;
            end--;
        }
        st = 0;
        end = k - 1;
        // reverse k elements
        while (st < end) {
            int temp = arr[st];
            arr[st] = arr[end];
            arr[end] = temp;
            end--;
            st++;
        }
        // reverse next elements after k
        st = k;
        end = arr.length - 1;
        while (st < end) {
            int temp = arr[st];
            arr[st] = arr[end];
            arr[end] = temp;
            st++;
            end--;
        }
    }

    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + ",");
        }
    }

    public static void main(String args[]) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
        rotateKSteps(arr, 3);
        printArray(arr);
    }
}
