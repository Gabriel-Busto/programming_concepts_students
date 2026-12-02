package algorithms;

@SuppressWarnings("JavaPrintToLogpoint")
public class KnapsackBruteForce {
    static class Item {
        int value;
        int weight;

        Item(int value, int weight) {
            this.value = value;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {
        Item[] items = {
                new Item(60, 10),
                new Item(100, 20),
                new Item(120, 30)
        };
        int capacity = 50;

        int maxValue = knapsack(items, capacity);
        System.out.println("Maximum value: " + maxValue);
    }

    /**
     * Returns the maximum value that can be put in a knapsack with the given capacity.
     * Each item can only be selected once. If you pack an item it consumes its weight in the capacity
     * Your algorithm should implement a brute-force approach with a time complexity
     * of O(2^n) where n is the number of items.
     *
     * @param items
     * @param capacity
     * @return
     */
    public static int knapsack(Item[] items, int capacity) {
        return knapsack(items, 0, capacity);
    }

    private static int knapsack(Item[] items, int index, int remainingCapacity) {
        // Base case: no more items to decide on
        if (index == items.length) {
            return 0;
        }

        // Option 1: skip this item
        int skip = knapsack(items, index + 1, remainingCapacity);

        // Option 2: take this item (only if it fits)
        int take = 0;
        if (items[index].weight <= remainingCapacity) {
            take = items[index].value
                    + knapsack(items, index + 1, remainingCapacity - items[index].weight);
        }

        return Math.max(skip, take);
    }
}