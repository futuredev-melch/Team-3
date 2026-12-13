
package tests;

import datastructures.BinarySearchTree;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class BinarySearchTreeTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("    BINARY SEARCH TREE TESTS");
        System.out.println("======================================");

        // ITERATIVE BST
        testIterativeInsertion();
        testIterativeSearch();
        testIterativeDuplicate();
        testIterativeInvalidInput();
        testIterativeDeletionLeaf();
        testIterativeDeletionOneChild();
        testIterativeDeletionTwoChildren();
        testIterativeDeletionRoot();
        testIterativeTraversals();
        testIterativeEmptyTree();

        // RECURSIVE BST
        testRecursiveInsertion();
        testRecursiveSearch();
        testRecursiveDuplicate();
        testRecursiveInvalidInput();
        testRecursiveDeletionLeaf();
        testRecursiveDeletionOneChild();
        testRecursiveDeletionTwoChildren();
        testRecursiveDeletionRoot();
        testRecursiveTraversals();
        testRecursiveEmptyTree();

        // TREE INDEPENDENCE
        testIndependentTrees();

        System.out.println("\n======================================");
        System.out.println("             TEST RESULTS");
        System.out.println("======================================");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total : " + (passed + failed));
        System.out.println("======================================");
    }

    private static void check(String name, boolean condition) {

        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    // Captures output from traversal methods
    private static String captureOutput(Runnable action) {

        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));
            action.run();
        } finally {
            System.setOut(original);
        }

        return output.toString().trim();
    }

    // ======================================
    // ITERATIVE BST TESTS
    // ======================================

    private static void testIterativeInsertion() {

        BinarySearchTree bst = new BinarySearchTree();

        check("Iterative insertion succeeds",
                bst.insertIterative("HH002"));

        check("Second iterative insertion succeeds",
                bst.insertIterative("HH001"));

        check("Third iterative insertion succeeds",
                bst.insertIterative("HH003"));

        check("Iterative count is three",
                bst.countIterative() == 3);
    }

    private static void testIterativeSearch() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertIterative("HH002");
        bst.insertIterative("HH001");
        bst.insertIterative("HH003");

        check("Iterative search finds existing root",
                bst.searchIterative("HH002"));

        check("Iterative search finds existing child",
                bst.searchIterative("HH001"));

        check("Iterative search is case-insensitive",
                bst.searchIterative("hh003"));

        check("Iterative search returns false for missing ID",
                !bst.searchIterative("HH999"));

        check("Iterative search handles null",
                !bst.searchIterative(null));
    }

    private static void testIterativeDuplicate() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertIterative("HH001");

        check("Iterative BST rejects duplicate ID",
                !bst.insertIterative("HH001"));

        check("Iterative BST rejects case-insensitive duplicate",
                !bst.insertIterative("hh001"));

        check("Duplicate does not increase node count",
                bst.countIterative() == 1);
    }

    private static void testIterativeInvalidInput() {

        BinarySearchTree bst = new BinarySearchTree();

        check("Iterative insertion rejects null",
                !bst.insertIterative(null));

        check("Iterative insertion rejects blank ID",
                !bst.insertIterative("   "));

        check("Invalid insertion does not change count",
                bst.countIterative() == 0);
    }

    private static void testIterativeDeletionLeaf() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertIterative("HH002");
        bst.insertIterative("HH001");
        bst.insertIterative("HH003");

        check("Iterative deletion of leaf succeeds",
                bst.deleteIterative("HH001"));

        check("Deleted leaf cannot be found",
                !bst.searchIterative("HH001"));

        check("Count decreases after leaf deletion",
                bst.countIterative() == 2);
    }

    private static void testIterativeDeletionOneChild() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertIterative("HH002");
        bst.insertIterative("HH001");
        bst.insertIterative("HH000");

        check("Iterative deletion of one-child node succeeds",
                bst.deleteIterative("HH001"));

        check("Child remains accessible after deletion",
                bst.searchIterative("HH000"));

        check("Count is correct after one-child deletion",
                bst.countIterative() == 2);
    }

    private static void testIterativeDeletionTwoChildren() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertIterative("HH002");
        bst.insertIterative("HH001");
        bst.insertIterative("HH003");
        bst.insertIterative("HH004");

        check("Iterative deletion of two-child node succeeds",
                bst.deleteIterative("HH003"));

        check("Deleted two-child node cannot be found",
                !bst.searchIterative("HH003"));

        check("Successor remains accessible",
                bst.searchIterative("HH004"));

        check("Count is correct after two-child deletion",
                bst.countIterative() == 3);
    }

    private static void testIterativeDeletionRoot() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertIterative("HH002");
        bst.insertIterative("HH001");
        bst.insertIterative("HH003");

        check("Iterative root deletion succeeds",
                bst.deleteIterative("HH002"));

        check("Remaining nodes are accessible",
                bst.searchIterative("HH001")
                        && bst.searchIterative("HH003"));

        check("Root deletion updates count",
                bst.countIterative() == 2);

        check("Deleting missing ID returns false",
                !bst.deleteIterative("HH999"));

        check("Deleting null ID returns false",
                !bst.deleteIterative(null));
    }

    private static void testIterativeTraversals() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertIterative("HH002");
        bst.insertIterative("HH001");
        bst.insertIterative("HH003");

        String inorder = captureOutput(bst::inorderIterative);
        String preorder = captureOutput(bst::preorderIterative);
        String postorder = captureOutput(bst::postorderIterative);

        check("Iterative inorder traversal is correct",
                inorder.equals("HH001 HH002 HH003"));

        check("Iterative preorder traversal is correct",
                preorder.equals("HH002 HH001 HH003"));

        check("Iterative postorder traversal is correct",
                postorder.equals("HH001 HH003 HH002"));
    }

    private static void testIterativeEmptyTree() {

        BinarySearchTree bst = new BinarySearchTree();

        check("Empty iterative tree has zero nodes",
                bst.countIterative() == 0);

        check("Empty iterative search returns false",
                !bst.searchIterative("HH001"));

        check("Empty iterative inorder displays empty message",
                captureOutput(bst::inorderIterative)
                        .equals("Tree is empty."));

        check("Empty iterative preorder displays empty message",
                captureOutput(bst::preorderIterative)
                        .equals("Tree is empty."));

        check("Empty iterative postorder displays empty message",
                captureOutput(bst::postorderIterative)
                        .equals("Tree is empty."));
    }

    // ======================================
    // RECURSIVE BST TESTS
    // ======================================

    private static void testRecursiveInsertion() {

        BinarySearchTree bst = new BinarySearchTree();

        check("Recursive insertion succeeds",
                bst.insertRecursive("HH002"));

        check("Second recursive insertion succeeds",
                bst.insertRecursive("HH001"));

        check("Third recursive insertion succeeds",
                bst.insertRecursive("HH003"));

        check("Recursive count is three",
                bst.countRecursive() == 3);
    }

    private static void testRecursiveSearch() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertRecursive("HH002");
        bst.insertRecursive("HH001");
        bst.insertRecursive("HH003");

        check("Recursive search finds existing root",
                bst.searchRecursive("HH002"));

        check("Recursive search finds existing child",
                bst.searchRecursive("HH001"));

        check("Recursive search is case-insensitive",
                bst.searchRecursive("hh003"));

        check("Recursive search returns false for missing ID",
                !bst.searchRecursive("HH999"));

        check("Recursive search handles null",
                !bst.searchRecursive(null));
    }

    private static void testRecursiveDuplicate() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertRecursive("HH001");

        check("Recursive BST rejects duplicate ID",
                !bst.insertRecursive("HH001"));

        check("Recursive BST rejects case-insensitive duplicate",
                !bst.insertRecursive("hh001"));

        check("Duplicate does not increase node count",
                bst.countRecursive() == 1);
    }

    private static void testRecursiveInvalidInput() {

        BinarySearchTree bst = new BinarySearchTree();

        check("Recursive insertion rejects null",
                !bst.insertRecursive(null));

        check("Recursive insertion rejects blank ID",
                !bst.insertRecursive("   "));

        check("Invalid insertion does not change count",
                bst.countRecursive() == 0);
    }

    private static void testRecursiveDeletionLeaf() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertRecursive("HH002");
        bst.insertRecursive("HH001");
        bst.insertRecursive("HH003");

        check("Recursive deletion of leaf succeeds",
                bst.deleteRecursive("HH001"));

        check("Deleted leaf cannot be found",
                !bst.searchRecursive("HH001"));

        check("Count decreases after leaf deletion",
                bst.countRecursive() == 2);
    }

    private static void testRecursiveDeletionOneChild() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertRecursive("HH002");
        bst.insertRecursive("HH001");
        bst.insertRecursive("HH000");

        check("Recursive deletion of one-child node succeeds",
                bst.deleteRecursive("HH001"));

        check("Child remains accessible after deletion",
                bst.searchRecursive("HH000"));

        check("Count is correct after one-child deletion",
                bst.countRecursive() == 2);
    }

    private static void testRecursiveDeletionTwoChildren() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertRecursive("HH002");
        bst.insertRecursive("HH001");
        bst.insertRecursive("HH003");
        bst.insertRecursive("HH004");

        check("Recursive deletion of two-child node succeeds",
                bst.deleteRecursive("HH003"));

        check("Deleted two-child node cannot be found",
                !bst.searchRecursive("HH003"));

        check("Successor remains accessible",
                bst.searchRecursive("HH004"));

        check("Count is correct after two-child deletion",
                bst.countRecursive() == 3);
    }

    private static void testRecursiveDeletionRoot() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertRecursive("HH002");
        bst.insertRecursive("HH001");
        bst.insertRecursive("HH003");

        check("Recursive root deletion succeeds",
                bst.deleteRecursive("HH002"));

        check("Remaining nodes are accessible",
                bst.searchRecursive("HH001")
                        && bst.searchRecursive("HH003"));

        check("Root deletion updates count",
                bst.countRecursive() == 2);

        check("Deleting missing ID returns false",
                !bst.deleteRecursive("HH999"));

        check("Deleting null ID returns false",
                !bst.deleteRecursive(null));
    }

    private static void testRecursiveTraversals() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertRecursive("HH002");
        bst.insertRecursive("HH001");
        bst.insertRecursive("HH003");

        String inorder = captureOutput(bst::inorderRecursive);
        String preorder = captureOutput(bst::preorderRecursive);
        String postorder = captureOutput(bst::postorderRecursive);

        check("Recursive inorder traversal is correct",
                inorder.equals("HH001 HH002 HH003"));

        check("Recursive preorder traversal is correct",
                preorder.equals("HH002 HH001 HH003"));

        check("Recursive postorder traversal is correct",
                postorder.equals("HH001 HH003 HH002"));
    }

    private static void testRecursiveEmptyTree() {

        BinarySearchTree bst = new BinarySearchTree();

        check("Empty recursive tree has zero nodes",
                bst.countRecursive() == 0);

        check("Empty recursive search returns false",
                !bst.searchRecursive("HH001"));

        check("Empty recursive inorder displays empty message",
                captureOutput(bst::inorderRecursive)
                        .equals("Tree is empty."));

        check("Empty recursive preorder displays empty message",
                captureOutput(bst::preorderRecursive)
                        .equals("Tree is empty."));

        check("Empty recursive postorder displays empty message",
                captureOutput(bst::postorderRecursive)
                        .equals("Tree is empty."));
    }

    // ======================================
    // TREE INDEPENDENCE TEST
    // ======================================

    private static void testIndependentTrees() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insertIterative("HH001");

        check("Iterative insertion does not populate recursive tree",
                bst.countRecursive() == 0);

        bst.insertRecursive("HH002");

        check("Recursive insertion does not change iterative tree",
                bst.countIterative() == 1);

        check("Iterative tree contains only its own ID",
                bst.searchIterative("HH001")
                        && !bst.searchIterative("HH002"));

        check("Recursive tree contains only its own ID",
                bst.searchRecursive("HH002")
                        && !bst.searchRecursive("HH001"));
    }
}
