import java.util.Scanner;

public class Ques28 {
    public static int countValleys(int n, String path) {
        int level = 0;
        int valleys = 0;
        for (int i = 0; i < n; i++) {
            char step = path.charAt(i);
            if (step == 'U') {
                level++;
                if (level == 0)
                    valleys++;
            } else if (step == 'D') {
                level--;
            }
        }
        return valleys;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String path = sc.next();
        int result = countValleys(n, path);
        System.out.println(result);
    }
}
