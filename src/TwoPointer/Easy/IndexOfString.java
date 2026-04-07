package TwoPointer.Easy;

public class IndexOfString {

    static void main() {

        String str1 = "sadbutsad";
        String str2 = "sad";
        findIndexOfString(str1, str2);

    }

    private static void findIndexOfString(String str1, String str2) {

        int index1 = str1.indexOf(str2);

        System.out.println(index1);

    }

}
