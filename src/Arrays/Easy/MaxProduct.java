package Arrays.Easy;

/**
 * How to find maximum product of two integers in the array where all elements are positive.
 *
 * Example
 *
 * int[] intArray = {10,20,30,40,50};
 * maxProduct(intArray) // (40,50)
 *
 */
public class MaxProduct {
    static void main() {
        int[] intArray = {10,20,30,40,50};
        String returnedPairs=findMaxProduct(intArray);
        System.out.println(returnedPairs);
    }

    private static String findMaxProduct(int[] arr) {

        int maximum_product =0;
        String pairs = "";
        for(int i=0;i<arr.length;i++) {
            for(int j=i+1;j<arr.length;j++) {
                if (arr[i] * arr[j] > maximum_product) {
                    maximum_product = arr[i] * arr[j];
                    pairs = arr[i] + ","+ arr[j];

                }
            }
        }
        return pairs;
    }
}
