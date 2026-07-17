public class keypadcombination {
    public static String[] combinations = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    public static void KeypadCombination(String str, int idx, String combination) {
        if (idx == str.length()) {
            System.out.println(combination);
            return;
        }
        char currChar = str.charAt(idx);
        String mapping = combinations[currChar - '0'];
        for (int i = 0; i < mapping.length(); i++) {
            KeypadCombination(str, idx + 1, combination + mapping.charAt(i));
        }
    }   
    public static void main(String[] args) {
        String str = "23";
        KeypadCombination(str, 0, "");
    }
}
