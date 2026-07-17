public class permutation_leetcode_Backtracking {

    public static void permutation(int[] arr, String perm) {

        // base case
        if (arr.length == 0) {
            System.out.println(perm);
            return;
        }

        for (int i = 0; i < arr.length; i++) {

            int currNum = arr[i];

            int newarr[] = new int[arr.length - 1];

            System.arraycopy(arr, 0, newarr, 0, i); //System.arraycopy(sourceArray, sourceStartIndex, destinationArray, destinationStartIndex, numberOfElements);
            System.arraycopy(arr, i + 1, newarr, i, arr.length - i - 1);

            permutation(newarr, perm + currNum);
        }
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3};
        permutation(arr, "");
    }
}