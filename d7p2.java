import java.util.*;

public class PrintMap {

    // Generic method
    public static <K, V> void printMap(Map<K, V> map) {

        for (Map.Entry<K, V> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static void main(String[] args) {

        Map<Integer, String> studentMap = new HashMap<>();

        studentMap.put(101, "Ayush");
        studentMap.put(102, "Rahul");
        studentMap.put(103, "Sneha");

        printMap(studentMap);
    }
}