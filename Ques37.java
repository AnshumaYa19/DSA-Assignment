public class Ques37 {
    public static boolean RotationString(String str, String goal) {
        if (str.length() != goal.length()) {
            return false;
        }
        String temp = str + str;
        if (temp.contains(goal)) {
            return true;
        }
        return false;
    }

    public static void main(String args[]) {
        String str = "abcde";
        String goal = "bcdea";
        System.out.println(RotationString(str, goal));
    }
}
