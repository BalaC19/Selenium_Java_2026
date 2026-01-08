package strtjava;
import java.util.HashMap;
import java.util.Map;

public class RemoveDuplicateNumbersusingHashmap {

    public static void main(String[] args) {
        int[] a = {2, 3, 4, 2, 3, 4, 3, 2, 1, 5, 66, 5, 78, 67, 45};

        // Step 1: Count occurrences using HashMap
        HashMap<Integer, Integer> countMap = new HashMap<>();
        for (int num : a) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        // Step 2: Print numbers that appear only once
        for (int num : a) {	
            if (countMap.get(num) == 1) {
                System.out.print(num + " ");
            }
        }
    }
}
