package algorithms;


interface SwapList {
    /**
     * Get the number of elements in the list
     */
    int getSize();
    /**
     * Get the first element of the list
     */
    int getFirst();
    /**
     * Get the second element of the list
     */
    int getSecond();
    /**
     * Swap the first and second element of the list
     */
    void swap();
    /**
     * Take the first element and put it at the end of the list
     */
    void pop();
    /*
      Get the first element to the end of the list
     */

    /**
     * You have to sorts a list of integers in increasing order.
     * This ist is a bit special since you only have access to the first two elements.
     * We expect your algorithm to run in O(n^2), where n is the size of the list.
     * Precisely, we expect that you make at MOST n^2 calls to list.pop() and at
     * MOST n^2 calls to list.swap().
     * You will pass the tests if
     * - The list is sorted AND
     * - You make less than n^2 calls to swap AND
     * - you make less than n^2 calls to pop
     * @param list: a list of integers to be sorted.
     */
    public static void sort(SwapList list) {
        // The Loop with an invariant that you should maintain
        int n = list.getSize();
        for(int iter = 0; iter < list.getSize() - 1; iter++) {
            // Invariant: the 'iter' biggest elements are at the end of the list and are sorted.
            // Example, at iteration iter=3, the three lasts elements are the three biggest elements in the list, and
            //  they are in the increasing order.
            int unsorted = n - iter;
            for (int i = 0; i < unsorted - 1; i++) {
                if (list.getFirst()  > list.getSecond()) {list.swap();}
                list.pop();
            }
            // à la première itération, on a le max1 en premier
            // puis on envoie le max1 à la fin
            // à la deuxième itération, unsorted est plus petit donc on n'examine pas max1 ; on a en premier max2 < max1
            // et max1 se retrouve juste avant comme on a dégagé le reste unsorted à la fin
            // puis on pop max2, puis max1, et : [max2][max1][unsorted] -> [unsorted][max2][max1]

            for (int i = 0; i < iter + 1; i++) {list.pop();}
            }
        }
        // Here, if you followed the invariant proposed above, the list should be sorted!
    }



