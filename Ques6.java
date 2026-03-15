import java.util.Scanner;

public class Ques6 {
    public static String findMinDiscountProduct(int n, String[] items) {
        int minDiscount = Integer.MAX_VALUE;
        String product = "";
        for (int i = 0; i < n; i++) {
            String[] data = items[i].split(",");
            String name = data[0];
            int price = Integer.parseInt(data[1]);
            int discountPercent = Integer.parseInt(data[2]);
            int discountAmount = (price * discountPercent) / 100;
            if (discountAmount < minDiscount) {
                minDiscount = discountAmount;
                product = name;
            }
        }
        return product;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        String[] items = new String[n];
        for (int i = 0; i < n; i++) {
            items[i] = sc.nextLine();
        }
        String result = findMinDiscountProduct(n, items);
        System.out.println(result);
    }
}
