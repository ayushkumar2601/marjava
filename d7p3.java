import java.util.*;

public class MergeLists {

    // Generic method
    public static <T> List<T> mergeAlternate(List<T> list1, List<T> list2) {

        List<T> mergedList = new ArrayList<>();

        int max = Math.max(list1.size(), list2.size());

        for (int i = 0; i < max; i++) {

            if (i < list1.size()) {
                mergedList.add(list1.get(i));
            }

            if (i < list2.size()) {
                mergedList.add(list2.get(i));
            }
        }

        return mergedList;
    }

    public static void main(String[] args) {

        List<Integer> list1 = Arrays.asList(1, 3, 5);
        List<Integer> list2 = Arrays.asList(2, 4, 6);

        List<Integer> result = mergeAlternate(list1, list2);

        System.out.println("Merged List: " + result);
    }
}