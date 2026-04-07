package Arrays.Easy;

/**
 * 2D Arrays
 * Given 2D array calculate the sum of diagonal elements.
 *
 * Example
 *
 * myArray2D= {{1,2,3},{4,5,6},{7,8,9}};
 *
 * sumDiagonalElements(myArray2D) # 15
 */
public class SumOfTwoDArray {
    static void main() {

        int[][] myArray2D= {{1,2,3},{4,5,6},{7,8,9}};
        sumDiagonalElements(myArray2D);

    }

    public static int sumDiagonalElements(int[][] array) {
        int sum =0;
        for (int i=0;i<=array.length-1;i++ ){
            for(int j=0;j<=array.length-1;j++){
                if (i==j) {
                    sum += array[i][j];
                }
            }
        }
        return sum;
    }
}
