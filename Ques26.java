public class Ques26 {
    public static String moveHash(String str) {
        int len = str.length();
        int count = 0;
        String str1 = new String();
        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == '#') {
                count++;
            } else {
                str1 += str.charAt(i);
            }
        }
        String result = "";
        for (int i = 0; i < count; i++) {
            result += '#';
        }
        return result + str1;
    }

    public static void main(String args[]) {
        String str = "Move#Hash#to#Front";
        System.out.println(moveHash(str));
    }
}
