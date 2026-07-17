public class subsequence {
    public static void subsequence(String str, int idx, String newStr) {
        if (idx == str.length()) {
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(idx);
        // to be
        subsequence(str, idx + 1, newStr + currChar);
        // not to be
        subsequence(str, idx + 1, newStr);
    }
    public static void main(String[] args) {
        String str = "abc";
        subsequence(str, 0, "");
    }
}
