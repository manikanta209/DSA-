package Arrays.Easy;

/**
 * Finding a Number in an Array
 * Write a program to check if an array contains a number in Java.
 *
 * int[] intArray = {1,2,3,4,5,6};
 * searchInArray(intArray, 6); // 5
 */
public class FindNumber {
    public static void main(String[] args) {
        int[] intArr={1,2,3,4,5,6};
        int num=6;
        searchArray(intArr,num);
    }

    private static int searchArray(int[] intArr, int num) {
        for (int i = 0; i < intArr.length; i++) {
            if (intArr[i] == num) {
                System.out.println(i);
                return i;
            }
        }
        return -1;
    }
}
