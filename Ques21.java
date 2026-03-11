import java.util.*;

public class Ques21 {
    public static int maxProduct(int arr[]) {
        int minProduct = arr[0];
        int maxProduct = arr[0];
        int result = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < 0) {
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            maxProduct = Math.max(maxProduct * arr[i], arr[i]);
            minProduct = Math.min(minProduct * arr[i], arr[i]);

            result = Math.max(result, maxProduct);
        }
        return result;
    }

    public static void main(String args[]) {
        int arr[] = { -2, 0, -1 };
        System.out.println(maxProduct(arr));
    }
}
