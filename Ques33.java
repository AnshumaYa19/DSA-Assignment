public class Ques33 {
    public static char nonRepetingCharacter(String str) {
        int count[] = new int[26];
        for (int i = 0; i < str.length(); i++) {
            count[str.charAt(i) - 'a']++;
        }
        for (int i = 0; i < str.length(); i++) {
            if (count[str.charAt(i) - 'a'] == 1) {
                return str.charAt(i);
            }
        }
        return 0;
    }

    public static void main(String args[]) {
        String str = "swis";
        System.out.println(nonRepetingCharacter(str));
    }
}
