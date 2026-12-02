package algorithms;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


/**
 * Question:
 *
 * You are asked to retrieve the elements of the binary search tree
 * in decreasing order (see the TODO below)
 *
 * Once it is done, copy-paste the complete class in Inginious also with the imports
 *
 *
 * A Binary Search Tree is a Data Structure that represents
 * a set (no duplicates thus) of integers stored such that
 * for a given node, keys in the left subtree are ALL smaller that the key in the node
 *                   keys in the right subtree are ALL larger than the key in the node
 *
 * Your algorithm should have a time complexity of Theta(n)
 * where n is the number of elements in the set.
 *
 * Feel free to add methods or fields in the class but do not modify
 * the signature and behavior of existing code
 *
 */
public class BinarySearchTree {
    
    private Node root;             // root of BST

    private class Node {

        private int key;           // sorted by key
        private Node left, right;  // left and right subtrees

        public Node(int key) {
            this.key = key;
        }
    }


    public BinarySearchTree() {}
 
    public void insert(int key) {
        root = put(root, key);
    }

    private Node put(Node x, int key) {
        if (x == null) {
            return new Node(key);
        }
        if (key < x.key) {
            x.left  = put(x.left,  key);
        }
        else if (key > x.key) {
            x.right = put(x.right, key);
        }
        return x;
    }

    /**
     * Return the list that contains the elements in decreasing order
     * The complexity should be Theta(n) where n is the number of elements in the set.
     * @return
     */
    public List<Integer> decreasing() {
        List<Integer> list = new ArrayList<>();
        infix(root, list);
        return list;
    }

    /**
     * on travaille par récurrence
     * on va regarder à droite jusqu'à ce qu'il y a de plus grand, puis on prend la valeur
     * puis on regarde à gauche, il n'y a rien, on revient à celui avant et on l'ajoute, puis on va à gauche
     * et on ajoute car c'est forcément le plus grand après tout ce qu'on vient de faire, puis on regarde après celui-là
     * si c'est fini, on remonte le infix droite, on rajoute, ...
     * en fait je sais pas lire, c'est ALL les valeurs qui sont plus grandes ou plus petites (et là c'est simple)
     * @param root
     * @param list
     */
    public void infix(Node root, List<Integer> list) {
        if (root != null) {
            infix(root.right, list);
            list.add(root.key);
            infix(root.left, list);
        }
    }



}
