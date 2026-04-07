package Arrays.Medium;

public class SortArray {
    static void main() {
        int[] arr = {10,9,1,1,2,8};
        int[] result = sortTheGivenArray(arr);
        for (int j : result) {
            System.out.print(j + " ");
        }
    }

    private static int[] sortTheGivenArray(int[] arr) {

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }
}
