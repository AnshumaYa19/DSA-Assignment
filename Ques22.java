import java.util.*;

public class Ques22 {
    public static int countPair(int arr[], int targetSum) {
        Arrays.sort(arr);
        int low = 0;
        int high = arr.length - 1;
        int count = 0;
        while (low < high) {
            if (arr[low] + arr[high] == targetSum) {
                count++;
                low++;
                high--;
            } else if (arr[low] + arr[high] < targetSum) {
                low++;
            } else {
                high--;
            }
        }
        return count;
    }

    public static void main(String args[]) {
        int arr[] = { 1, 5, 7, -1, 5 };
        System.out.println(countPair(arr, 6));
    }
}
