import java.util.*;

public class CompareArrays {

    // Generic method
    public static <T> boolean areEqual(T[] arr1, T[] arr2) {

        if (arr1.length != arr2.length) {
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Integer[] a1 = {1, 2, 3};
        Integer[] a2 = {1, 2, 3};

        String[] s1 = {"Java", "Python"};
        String[] s2 = {"Java", "C++"};

        System.out.println("Integer Arrays Equal: " + areEqual(a1, a2));
        System.out.println("String Arrays Equal: " + areEqual(s1, s2));
    }
}