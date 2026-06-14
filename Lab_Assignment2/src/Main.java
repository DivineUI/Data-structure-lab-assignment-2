import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Step 1: Initializing Processor ---");
        BatchProcessor<Integer> processor = new BatchProcessor<>();
        // Add single items (Number covers Double, Integer, etc.)
        processor.add(45);
        processor.add(12);

        // Step 2: Test 'addBatch' (? extends T)
        System.out.println("\n--- Step 2: Testing addBatch (? extends T) ---");
        List<Integer> integers = List.of(5, 80, 3, 50);
        processor.addBatch(integers); // Should compile! Integer extends Number
        processor.display(); // Expected: [45, 12, 5, 80, 3, 50]

        // Step 3: Test 'sort'
        System.out.println("\n--- Step 3: Testing sort() ---");
        // Note: Number does not implement Comparable by default in Java,
        // but for this simplified exercise, if we initialized T as Double or Integer,
        // we can sort. Let's see how filter/sort work with a comparable-compatible type.
        BatchProcessor<Integer> intProcessor = new BatchProcessor<>();
        intProcessor.addBatch(List.of(45, 12, 5, 80, 3, 50));
        intProcessor.sort();
        System.out.print("Sorted buffer: ");
        intProcessor.display(); // Expected: [3, 5, 12, 45, 50, 80]

        // Step 4: Test 'filterBelow' (Iterator)
        System.out.println("\n--- Step 4: Testing filterBelow() ---");
        intProcessor.filterBelow(15);
        System.out.print("Filtered buffer (>= 15): ");
        intProcessor.display(); // Expected: [45, 50, 80]

        // Step 5: Test 'drainTo' (? super T)
        System.out.println("\n--- Step 5: Testing drainTo (? super T) ---");
        List<Number> destinationList = new ArrayList<>();
        intProcessor.drainTo(destinationList); // Drains Integer to Number destination
        System.out.println("Destination List after drain: " + destinationList); // Expected: [45, 50, 80]
        System.out.print("Internal buffer after drain (should be empty): ");
        intProcessor.display(); // Expected: []

        // Step 6: Test 'toArray' conversion
        System.out.println("\n--- Step 6: Testing toArray() ---");
        BatchProcessor<String> strProcessor = new BatchProcessor<>();
        strProcessor.addBatch(List.of("Apple", "Orange", "Banana"));
        String[] strArray = strProcessor.toArray(new String[0]);
        System.out.println("Converted Array Type: " + strArray.getClass().getSimpleName());
        System.out.println("Array elements: " + java.util.Arrays.toString(strArray));
    }
}