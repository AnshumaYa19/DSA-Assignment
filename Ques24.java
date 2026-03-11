import java.util.Arrays;

public class Ques24 {
    public static int majorityElement(int arr[]) {
        Arrays.sort(arr);
        int count = 0;
        int major = arr.length / 2;
        int majorityCount = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
                if (count > major) {
                    majorityCount = count;

                }
            }
            count = 0;
        }
        return majorityCount;
    }

    public static void main(String args[]) {
        int arr[] = { 3, 2, 3 };
        System.out.println(majorityElement(arr));
    }
}
