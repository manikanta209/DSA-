package Arrays.Easy;

/**
 * Best Score
 * Given an array, write a function to get first, second best scores from the array and return it in new array.
 *
 * Array may contain duplicates.
 *
 * Example :
 *
 * myArray = {84,85,86,87,85,90,85,83,23,45,84,1,2,0}
 * firstSecond(myArray) // {90, 87}
 */
public class BestScore {
    static void main() {
    int[] myArray = {84,85,86,87,85,90,85,83,23,45,84,1,2,0};
    removeDuplicates(myArray);
    }

    public static int[] removeDuplicates(int[] nums) {
        int firstHighest = 0;
        int secondHighest = 0;
        for (int score : nums) {
            if (score > firstHighest) {
                secondHighest = firstHighest;
                firstHighest = score;
            }
        }
        System.out.println(firstHighest);
        System.out.println(secondHighest);

        return new int[] {firstHighest, secondHighest};
    }
}
