package Arrays.Easy;

public class UnionOfTwoArrays {

    static void main() {

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {1, 2, 6, 7, 5};

        findUnionOfTwoArrays(arr1, arr2);
    }

    private static void findUnionOfTwoArrays(int[] arr1, int[] arr2) {

        //Create a new array two store union of arrays
        int[] union = new int[arr1.length + arr2.length];
        int k = 0;

        //Copy all elements from arr1
        for (int i = 0; i < arr1.length; i++) {
            union[k++] = arr1[i];
        }

        for (int i = 0; i < arr2.length; i++) {

            boolean isDuplicate = false;

            for (int j = 0; j < arr1.length; j++) {
                if (arr1[i] == arr2[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                union[k++] = arr2[i];
            }
        }
        for (int j = 0; j < k; j++) {
            System.out.print(union[j] + " ");
        }
    }
}
