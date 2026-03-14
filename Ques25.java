import java.util.ArrayList;
import java.util.Scanner;

public class Ques25 {
    public static void intersection(int arr1[], int arr2[]) {

        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < arr1.length; i++) {

            for (int j = 0; j < arr2.length; j++) {

                if (arr1[i] == arr2[j] && !result.contains(arr1[i])) {
                    result.add(arr1[i]);
                }
            }
        }

        System.out.println(result);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int nums1[] = new int[n1];
        for (int i = 0; i < n1; i++) {
            nums1[i] = sc.nextInt();
        }
        int n2 = sc.nextInt();
        int nums2[] = new int[n2];
        for (int i = 0; i < n2; i++) {
            nums2[i] = sc.nextInt();
        }
        intersection(nums1, nums2);
    }
}
