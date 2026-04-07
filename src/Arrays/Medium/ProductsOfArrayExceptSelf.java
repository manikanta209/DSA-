package Arrays.Medium;

public class ProductsOfArrayExceptSelf {

    static void main() {

        int[] nums = {1,2,4,6};
        int[] productsOfArrayExceptSelf = findProductsOfArrayExceptSelf(nums);
        for (int j : productsOfArrayExceptSelf) {
            System.out.print(j + " ");
        }
    }

    private static int[] findProductsOfArrayExceptSelf(int[] nums) {

        int n = nums.length;
        int[] result = new int[n];

        //1. Left pass
        // result[i] = product of all elements to the LEFT of i
        result[0] = 1;      // nothing to the left of index 0
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }


        //2. Right pass
        // multiply result[i] with product of all elements to the RIGHT of i
        // we use variable to avoid extra memory, we can do as we did for left also
        int right = 1;   // nothing to the right of last index
        for(int i = n-1 ; i >= 0 ; i--) {
            result[i] = result[i] * right;
            right = right * nums[i];
        }

        return result;
    }

}

/**
 *
 * ------My solution it will take more time
 *
 * class Solution {
 *     public int[] productExceptSelf(int[] nums) {
 *         int n = nums.length;
 *         int res[]= new int[n];
 *         for(int i = 0;i<n;i++){
 *             int prod = 1;
 *             for(int j = 0;j<n;j++){
 *                 if(i!=j){
 *                     prod*=nums[j];
 *                 }
 *             }
 *             res[i] = prod;
 *         }
 *         return res;
 *     }
 * }
 *
 * // ─────────────────────────────────────────
 * // Approach 1 — Two Arrays (Easy to read)
 * // ─────────────────────────────────────────
 * int[] left  = new int[n];
 * int[] right = new int[n];
 *
 * left[0] = 1;
 * for (int i = 1; i < n; i++)
 *     left[i] = left[i-1] * nums[i-1];
 *
 * right[n-1] = 1;
 * for (int i = n-2; i >= 0; i--)
 *     right[i] = right[i+1] * nums[i+1];
 *
 * for (int i = 0; i < n; i++)
 *     result[i] = left[i] * right[i];
 */