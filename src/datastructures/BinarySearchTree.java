
package datastructures;

import java.util.Stack;

public class BinarySearchTree {

    private static class Node {
        String householdId;
        Node left;
        Node right;

        Node(String householdId) {
            this.householdId = householdId;
        }
    }

    private Node iterativeRoot;
    private Node recursiveRoot;

    // ==================================================
    // ITERATIVE INSERT
    // ==================================================

    public boolean insertIterative(String householdId) {

        if (householdId == null || householdId.trim().isEmpty()) {
            return false;
        }

        householdId = householdId.trim();

        if (iterativeRoot == null) {
            iterativeRoot = new Node(householdId);
            return true;
        }

        Node current = iterativeRoot;

        while (true) {

            int comparison = householdId.compareToIgnoreCase(current.householdId);

            if (comparison == 0) {
                return false;
            }

            if (comparison < 0) {

                if (current.left == null) {
                    current.left = new Node(householdId);
                    return true;
                }

                current = current.left;

            } else {

                if (current.right == null) {
                    current.right = new Node(householdId);
                    return true;
                }

                current = current.right;
            }
        }
    }

    // ==================================================
    // RECURSIVE INSERT
    // ==================================================

    public boolean insertRecursive(String householdId) {

        if (householdId == null || householdId.trim().isEmpty()) {
            return false;
        }

        String id = householdId.trim();

        if (searchRecursive(id)) {
            return false;
        }

        recursiveRoot = insertRecursiveNode(recursiveRoot, id);
        return true;
    }

    private Node insertRecursiveNode(Node root, String householdId) {

        if (root == null) {
            return new Node(householdId);
        }

        int comparison = householdId.compareToIgnoreCase(root.householdId);

        if (comparison < 0) {
            root.left = insertRecursiveNode(root.left, householdId);
        } else if (comparison > 0) {
            root.right = insertRecursiveNode(root.right, householdId);
        }

        return root;
    }

    // ==================================================
    // ITERATIVE SEARCH
    // ==================================================

    public boolean searchIterative(String householdId) {

        if (householdId == null) {
            return false;
        }

        Node current = iterativeRoot;

        while (current != null) {

            int comparison = householdId.compareToIgnoreCase(current.householdId);

            if (comparison == 0) {
                return true;
            }

            current = comparison < 0
                    ? current.left
                    : current.right;
        }

        return false;
    }

    // ==================================================
    // RECURSIVE SEARCH
    // ==================================================

    public boolean searchRecursive(String householdId) {

        if (householdId == null) {
            return false;
        }

        return searchRecursiveNode(recursiveRoot, householdId);
    }

    private boolean searchRecursiveNode(Node root, String householdId) {

        if (root == null) {
            return false;
        }

        int comparison = householdId.compareToIgnoreCase(root.householdId);

        if (comparison == 0) {
            return true;
        }

        return comparison < 0
                ? searchRecursiveNode(root.left, householdId)
                : searchRecursiveNode(root.right, householdId);
    }

    // ==================================================
    // ITERATIVE DELETE
    // ==================================================

    public boolean deleteIterative(String householdId) {

        if (householdId == null) {
            return false;
        }

        Node parent = null;
        Node current = iterativeRoot;

        while (current != null) {

            int comparison = householdId.compareToIgnoreCase(current.householdId);

            if (comparison == 0) {
                break;
            }

            parent = current;

            current = comparison < 0
                    ? current.left
                    : current.right;
        }

        if (current == null) {
            return false;
        }

        // Case 1: Node has two children
        if (current.left != null && current.right != null) {

            Node successorParent = current;
            Node successor = current.right;

            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }

            current.householdId = successor.householdId;

            current = successor;
            parent = successorParent;
        }

        // Case 2: Node has zero or one child
        Node child = current.left != null
                ? current.left
                : current.right;

        if (parent == null) {
            iterativeRoot = child;
        } else if (parent.left == current) {
            parent.left = child;
        } else {
            parent.right = child;
        }

        return true;
    }

    // ==================================================
    // RECURSIVE DELETE
    // ==================================================

    public boolean deleteRecursive(String householdId) {

        if (householdId == null || !searchRecursive(householdId)) {
            return false;
        }

        recursiveRoot = deleteRecursiveNode(recursiveRoot, householdId);
        return true;
    }

    private Node deleteRecursiveNode(Node root, String householdId) {

        if (root == null) {
            return null;
        }

        int comparison = householdId.compareToIgnoreCase(root.householdId);

        if (comparison < 0) {

            root.left = deleteRecursiveNode(root.left, householdId);

        } else if (comparison > 0) {

            root.right = deleteRecursiveNode(root.right, householdId);

        } else {

            if (root.left == null) {
                return root.right;
            }

            if (root.right == null) {
                return root.left;
            }

            Node successor = findMinimum(root.right);
            root.householdId = successor.householdId;

            root.right = deleteRecursiveNode(
                    root.right, successor.householdId);
        }

        return root;
    }

    private Node findMinimum(Node root) {

        while (root.left != null) {
            root = root.left;
        }

        return root;
    }

    // ==================================================
    // ITERATIVE TRAVERSALS
    // ==================================================

    public void inorderIterative() {

        if (iterativeRoot == null) {
            System.out.println("Tree is empty.");
            return;
        }

        Stack<Node> stack = new Stack<>();
        Node current = iterativeRoot;

        while (current != null || !stack.isEmpty()) {

            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            current = stack.pop();

            System.out.print(current.householdId + " ");

            current = current.right;
        }

        System.out.println();
    }

    public void preorderIterative() {

        if (iterativeRoot == null) {
            System.out.println("Tree is empty.");
            return;
        }

        Stack<Node> stack = new Stack<>();
        stack.push(iterativeRoot);

        while (!stack.isEmpty()) {

            Node current = stack.pop();

            System.out.print(current.householdId + " ");

            if (current.right != null) {
                stack.push(current.right);
            }

            if (current.left != null) {
                stack.push(current.left);
            }
        }

        System.out.println();
    }

    public void postorderIterative() {

        if (iterativeRoot == null) {
            System.out.println("Tree is empty.");
            return;
        }

        Stack<Node> firstStack = new Stack<>();
        Stack<Node> secondStack = new Stack<>();

        firstStack.push(iterativeRoot);

        while (!firstStack.isEmpty()) {

            Node current = firstStack.pop();
            secondStack.push(current);

            if (current.left != null) {
                firstStack.push(current.left);
            }

            if (current.right != null) {
                firstStack.push(current.right);
            }
        }

        while (!secondStack.isEmpty()) {
            System.out.print(secondStack.pop().householdId + " ");
        }

        System.out.println();
    }

    // ==================================================
    // RECURSIVE TRAVERSALS
    // ==================================================

    public void inorderRecursive() {
        if (recursiveRoot == null) {
            System.out.println("Tree is empty.");
            return;
        }

        inorderRecursiveDisplay(recursiveRoot);
        System.out.println();
    }

    public void preorderRecursive() {
        if (recursiveRoot == null) {
            System.out.println("Tree is empty.");
            return;
        }

        preorderDisplay(recursiveRoot);
        System.out.println();
    }

    public void postorderRecursive() {
        if (recursiveRoot == null) {
            System.out.println("Tree is empty.");
            return;
        }

        postorderDisplay(recursiveRoot);
        System.out.println();
    }

    // ==================================================
    // DISPLAY HELPERS
    // ==================================================

    private void inorderRecursiveDisplay(Node root) {

        if (root == null) {
            return;
        }

        inorderRecursiveDisplay(root.left);
        System.out.print(root.householdId + " ");
        inorderRecursiveDisplay(root.right);
    }

    private void preorderDisplay(Node root) {

        if (root == null) {
            return;
        }

        System.out.print(root.householdId + " ");
        preorderDisplay(root.left);
        preorderDisplay(root.right);
    }

    private void postorderDisplay(Node root) {

        if (root == null) {
            return;
        }

        postorderDisplay(root.left);
        postorderDisplay(root.right);
        System.out.print(root.householdId + " ");
    }

    // ==================================================
    // COUNT NODES
    // ==================================================

    public int countIterative() {
        return countNodes(iterativeRoot);
    }

    public int countRecursive() {
        return countNodes(recursiveRoot);
    }

    private int countNodes(Node root) {

        if (root == null) {
            return 0;
        }

        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}
