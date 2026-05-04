/**
 I acKnowledge the use of a large language model called Deep Seek to assist me in understanding what tenary heap sort is, debugging my code
 and the prompt used was " What is a ternary heap sort and how do you code it "
 */
public class Practical23A {


    public static void print(int heap[]) {
        if (heap == null || heap.length <= 1) {
            return;
        }

        // Start from index 1 (first actual node)
        for (int i = 1; i < heap.length; i++) {
            // Calculate child indices for ternary heap: children at 3i-1, 3i, 3i+1
            int child1 = 3 * i - 1;
            int child2 = 3 * i;
            int child3 = 3 * i + 1;

            // Build output string for this node
            StringBuilder children = new StringBuilder();
            boolean hasAnyChild = false;

            if (child1 < heap.length && heap[child1] != Integer.MIN_VALUE) { // Assuming valid heap values
                children.append(heap[child1]);
                hasAnyChild = true;
            }
            if (child2 < heap.length && heap[child2] != Integer.MIN_VALUE) {
                if (hasAnyChild) children.append(", ");
                children.append(heap[child2]);
                hasAnyChild = true;
            }
            if (child3 < heap.length && heap[child3] != Integer.MIN_VALUE) {
                if (hasAnyChild) children.append(", ");
                children.append(heap[child3]);
                hasAnyChild = true;
            }


            if (i < heap.length) {
                System.out.println("Node " + heap[i] + " -> " + (hasAnyChild ? children.toString() : ""));
            }
        }
    }

   //Question 2
    public static int validate(int heap[]) {

        if (heap == null || heap.length <= 2) { // length <= 2 means only index 0 and possibly index 1
            return 1;
        }

        boolean isMinHeap = true;
        boolean isMaxHeap = true;

        // Check from index 1 to the second-last group of nodes (parents)
        for (int i = 1; i < heap.length; i++) {
            int child1 = 3 * i - 1;
            int child2 = 3 * i;
            int child3 = 3 * i + 1;

            // Check each child that exists within array bounds
            if (child1 < heap.length) {
                if (heap[i] > heap[child1]) isMinHeap = false;
                if (heap[i] < heap[child1]) isMaxHeap = false;
            }
            if (child2 < heap.length) {
                if (heap[i] > heap[child2]) isMinHeap = false;
                if (heap[i] < heap[child2]) isMaxHeap = false;
            }
            if (child3 < heap.length) {
                if (heap[i] > heap[child3]) isMinHeap = false;
                if (heap[i] < heap[child3]) isMaxHeap = false;
            }

            // Early exit if neither min nor max heap property holds
            if (!isMinHeap && !isMaxHeap) {
                return -1;
            }
        }

        // If at least one property holds throughout, it's valid
        return (isMinHeap || isMaxHeap) ? 1 : -1;
    }


    public static void main(String[] args) {
        System.out.println("=== Testing Question 1: Print Method ===\n");

        // Test 1: Valid min-heap (ternary)
        // Index:  0   1   2   3   4   5   6   7   8   9
        // Value:  X   10  20  30  40  50  60  70  80  90
        // Children of 10 (index1): 3*1-1=2(20), 3*1=3(30), 3*1+1=4(40)
        int[] heap1 = {0, 10, 20, 30, 40, 50, 60, 70, 80, 90};
        System.out.println("Test Heap 1:");
        print(heap1);
        System.out.println("\nValidate: " + (validate(heap1) == 1 ? "Valid (1)" : "Invalid (-1)"));
        System.out.println("---");

        // Test 2: Small array (only root)
        int[] heap2 = {0, 5};
        System.out.println("\nTest Heap 2 (single node):");
        print(heap2);
        System.out.println("\nValidate: " + (validate(heap2) == 1 ? "Valid (1)" : "Invalid (-1)"));
        System.out.println("---");

        // Test 3: Array with duplicates (should be valid if property holds)
        int[] heap3 = {0, 5, 5, 5, 6, 6, 6};
        System.out.println("\nTest Heap 3 (duplicates):");
        print(heap3);
        System.out.println("\nValidate: " + (validate(heap3) == 1 ? "Valid (1)" : "Invalid (-1)"));
        System.out.println("---");

        // Test 4: Negative values
        int[] heap4 = {0, -10, -5, -3, -2, -1};
        System.out.println("\nTest Heap 4 (negatives - min-heap):");
        print(heap4);
        System.out.println("\nValidate: " + (validate(heap4) == 1 ? "Valid (1)" : "Invalid (-1)"));
        System.out.println("---");

        // Test 5: Invalid heap (violates both min and max)
        int[] heap5 = {0, 10, 5, 30, 40};
        System.out.println("\nTest Heap 5 (invalid - 10 > 5 violates min, 10 < 5 violates max):");
        print(heap5);
        System.out.println("\nValidate: " + (validate(heap5) == 1 ? "Valid (1)" : "Invalid (-1)"));
        System.out.println("---");

        // Test 6: Last node has fewer than 3 children
        int[] heap6 = {0, 1, 3, 2, 4};
        System.out.println("\nTest Heap 6 (last node has fewer children):");
        print(heap6);
        System.out.println("\nValidate: " + (validate(heap6) == 1 ? "Valid (1)" : "Invalid (-1)"));
        System.out.println("---");

        // Test 7: Large array simulation (first 15 elements of valid min-heap)
        int[] heap7 = new int[16];
        heap7[0] = 0;
        for (int i = 1; i < heap7.length; i++) {
            heap7[i] = i * 10;
        }
        System.out.println("\nTest Heap 7 (larger array):");
        print(heap7);
        System.out.println("\nValidate: " + (validate(heap7) == 1 ? "Valid (1)" : "Invalid (-1)"));
        System.out.println("---");

        // Test 8: Valid max-heap
        int[] heap8 = {0, 100, 90, 80, 70, 60, 50, 40, 30, 20, 10};
        System.out.println("\nTest Heap 8 (valid max-heap):");
        print(heap8);
        System.out.println("\nValidate: " + (validate(heap8) == 1 ? "Valid (1)" : "Invalid (-1)"));
    }
}
