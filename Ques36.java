public class Ques36 {
    public static String LongestCommonPrefix(String strs[]) {
        if (strs == null || strs[0].length() == 0) {
            return " ";
        }
        String first = strs[0];
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < first.length(); i++) {
            char ch = first.charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (strs[j].length() > first.length() || strs[j].charAt(i) != ch) {
                    return res.toString();
                }
            }
            res.append(ch);
        }
        return res.toString();
    }

    public static void main(String args[]) {
        String arr[] = { "dog", "racecar", "car" };
        System.out.println(LongestCommonPrefix(arr));
    }
}
