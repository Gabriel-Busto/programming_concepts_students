package algorithms;


/**
 * Question:
 *
 * You are asked to clean a increasing sorted linked List (see the TODO below)
 * Cleaning the linkedList means keeping only one occurrence of each value.
 *
 * For instance cleaning: 3,3,3,4,5,5,6,6,6,7,9,9,9,9,10,10
 * Gives: 3,4,5,6,7,9,10
 *
 * Your algorithm should execute in Theta(n)
 * where n are the number of elements in the original list
 *
 */
public class CleanLinkedList {

    Node first = null;
    Node last = null;

    public void add(int v) {

        if (first == null) {
            first = new Node(v, null);
            last = first;
        }

        else {
            last.next = new Node(v, null);
            last = last.next;
        }
    }

    public void add(int ... values) {
        for (int v: values) {
            add(v);
        }
    }


    /**
     * Given the increasingly sorted list, it removes the duplicates
     * @return an increasingly sorted list containing the same set
     *         of elements as list but without duplicates.
     */
    public CleanLinkedList clean() {
        boolean notClean = true;
        Node current = first;

        while (notClean) {
            if (current == null || current.next == null) {
                notClean = false;
                break;
            }

            else if (current.v == current.next.v) {
                if (current.next == last) {
                    last = current;
                }
                current.next = current.next.next;
            }
            else {
                current = current.next;
            }
        }
        return this;
    }


    class Node {
        int v;
        Node next;
        // constructeur obligatoire de la classe Node
        Node(int v, Node next) {
            this.v = v;
            this.next = next;
        }
    }
}
