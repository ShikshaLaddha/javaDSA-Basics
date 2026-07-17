//backtracking is basically a method of solving problems by finding all the solutions to a problem and then choosing the best one. It is a general algorithm for finding all (or some) solutions to some computational problems, notably constraint satisfaction problems, that incrementally builds candidates to the solutions, and abandons a candidate ("backtracks") as soon as it determines that the candidate cannot possibly be completed to a valid solution.
public class permutationBacktracking {
    public static void permutation(String str, String perm,int idx) {
        //base case
        if (str.length() == 0) {
            System.out.println(perm);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char currchar= str.charAt(i);
            String newString= str.substring(0, i) + str.substring(i + 1);
            permutation(newString, perm + currchar, idx + 1);
        }
    }
    public static void main(String[] args) {
        String str = "abc";
        permutation(str, "", 0);
    }
}
