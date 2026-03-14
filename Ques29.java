public class Ques29 {
    public static void compressResult(String str) {
        int count = 1;
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            if (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {
                result = result + str.charAt(i) + count;
                count = 1;
            }
        }
        System.out.println(result);
    }

    public static void main(String args[]) {
        String str = "aaabbccddeeeef";
        compressResult(str);
    }
}
