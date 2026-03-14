public class Ques34 {
    public static boolean isPalindrom(String str) {
        int st = 0;
        int end = str.length() - 1;
        while (st < end) {
            if (str.charAt(st) != str.charAt(end)) {
                return false;
            }
            st++;
            end--;
        }
        return true;

    }

    public static void main(String args[]) {
        String str = "legal";
        System.out.println(isPalindrom(str));
    }

}
