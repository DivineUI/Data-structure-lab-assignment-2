import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
public class BatchProcessor<T extends Comparable<T>> {
    // 1. Storage: Use an internal ArrayList to store buffered elements
    private ArrayList<T> buffer;
    // 2. Constructor: Initialize an empty buffer
    public BatchProcessor() {
        this.buffer = new ArrayList<>();
    }

    public void add(T item) {
        this.buffer.add(item);
    }
    /**
     * 3. Producer Extends (Upper-Bounded Wildcard):
     * Merges a batch of elements from an incoming collection into the
     buffer.
     *
     * Why '? extends T'? It allows adding batches of subclasses of T
     * (e.g., if T is Number, we can safely read from
     Collection<Integer>).
     */
    public void addBatch(Collection<? extends T> incoming) {
        // Add all items from the incoming collection to the buffer
        this.buffer.addAll(incoming);
    }
    /**
     * 4. Consumer Super (Lower-Bounded Wildcard):
     * Drains all elements from the internal buffer into a destination
     collection,
     * and clears the buffer.
     *
     * Why '? super T'? It allows exporting T elements safely into a
     * collection of its supertypes (e.g., exporting Integer to
     Collection<Number>).
     */
    public void drainTo(Collection<? super T> destination) {
        // Copy all elements from the internal buffer to destination
        destination.addAll(this.buffer);
        //clear the internal buffer
        this.buffer.clear();
    }
        /**
         * 5. Safe Manipulation using Iterator:
         * Traverses the buffer and removes any element strictly less than
         the specified threshold.
         *
         * Hint: You MUST use Iterator.remove() to avoid
         ConcurrentModificationException.
         */
        public void filterBelow(T threshold) {
            //Implement using Iterator<T>
            Iterator<T> iterator = this.buffer.iterator();
            while (iterator.hasNext()) {
                T item = iterator.next();
                if (item.compareTo(threshold) < 0) {
                    iterator.remove();
                }
            }
        }
        /**
         * 6. Sorting with Collections utility:
         * Sorts the internal buffer in ascending order.
         */
        public void sort() {
            // Sorting the buffer
            Collections.sort(this.buffer);
        }
        /**
         * 7. Array Conversion (Circumventing erasure):
         * Returns a type-safe array of the buffered elements using the target
         array.
         */
        public T[] toArray(T[] targetArray) {
            // Converting the buffer into a type-safe array of type T
            return this.buffer.toArray(targetArray);
        }
        // Helper method to display the current buffer contents
        public void display() {
            System.out.println(buffer);
        }
    }
