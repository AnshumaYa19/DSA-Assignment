public class Ques38 {
    public static int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        int start = 0;
        boolean[] visited = new boolean[256];
        for (int end = 0; end < s.length(); end++) {
            while (visited[s.charAt(end)]) {
                visited[s.charAt(start)] = false;
                start++;
            }
            visited[s.charAt(end)] = true;
            maxLength = Math.max(maxLength, end - start + 1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String s1 = "abcabcbb";
        String s2 = "bbbbb";
        String s3 = "pwwkew";
        System.out.println("Output 1: " + lengthOfLongestSubstring(s1));
        System.out.println("Output 2: " + lengthOfLongestSubstring(s2));
        System.out.println("Output 3: " + lengthOfLongestSubstring(s3));
    }
}
