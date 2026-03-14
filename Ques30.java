public class Ques30 {
    public static String reverse(String str) {
        String revStr = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            revStr = revStr + str.charAt(i);
        }
        return revStr;
    }

    public static void main(String args[]) {
        String str = "Capgemini";
        System.out.println(reverse(str));
    }
}
