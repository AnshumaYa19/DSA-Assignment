import java.util.Scanner;

public class Ques16 {
    public static int findKthLargest(int arr[], int n, int k) {
        for (int i = 0; i < k; i++) {
            int maxIndex = 0;
            for (int j = 1; j < n; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }
            int kthLargest = arr[maxIndex];
            arr[maxIndex] = Integer.MIN_VALUE;

            if (i == k - 1)
                return kthLargest;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        int result = findKthLargest(arr, n, k);
        System.out.println(result);
    }
}
