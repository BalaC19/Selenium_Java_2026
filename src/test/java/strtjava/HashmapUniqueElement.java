package strtjava;

import java.util.HashMap;

public class HashmapUniqueElement {
    public static void main(String[] args) {
        int[] array = {1, 2, 2, 3, 4, 4, 5};
        HashMap<Integer, Boolean> uniqueElements = new HashMap<>();

        for (int element : array) {
            uniqueElements.put(element, true);
        }

        System.out.println("Unique elements:");
        for (Integer key : uniqueElements.keySet()) {
            System.out.print(key+ " ");
        }
        
    }
}
