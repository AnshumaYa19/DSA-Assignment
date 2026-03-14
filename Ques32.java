public class Ques32 {
    public static int nonRepetingCharacter(String str) {
        int count[] = new int[26];
        for (int i = 0; i < str.length(); i++) {
            count[str.charAt(i) - 'a']++;
        }
        for (int i = 0; i < str.length(); i++) {
            if (count[str.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String args[]) {
        String str = "aabb";
        System.out.println(nonRepetingCharacter(str));
    }
}
