
package ui;

import java.util.Scanner;
import classes.Household;
import services.HouseholdService;

import datastructures.BinarySearchTree;

public class HouseholdIDMenu {

    private final Scanner scanner;

    // Independent BST instances
    private final BinarySearchTree iterativeBST;
    private final BinarySearchTree recursiveBST;
    private final HouseholdService householdService;

    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";

public HouseholdIDMenu(
        Scanner scanner,
        HouseholdService householdService) {

    this.scanner = scanner;
    this.householdService = householdService;

    iterativeBST = new BinarySearchTree();
    recursiveBST = new BinarySearchTree();

    loadHouseholdIDs();
}

    public void display() {

        boolean back = false;

        while (!back) {

            System.out.println();
            System.out.println(GREEN
                    + "--------------------------------------------------");
            System.out.println("|              HOUSEHOLD ID MANAGEMENT             |");
            System.out.println("--------------------------------------------------"
                    + RESET);

            System.out.println("  [01] Iterative Binary Search Tree");
            System.out.println("  [02] Recursive Binary Search Tree");

            System.out.println();
            System.out.println(GREEN
                    + "--------------------------------------------------");
            System.out.println("  [00] Return to Household Management");
            System.out.println("--------------------------------------------------"
                    + RESET);

            int choice = readInt("Select an option: ");

            switch (choice) {

                case 1:
                    bstOperationsMenu(true);
                    break;

                case 2:
                    bstOperationsMenu(false);
                    break;

                case 0:
                    back = true;
                    break;

                default:
                    System.out.println(
                            RED + "Invalid option. Please try again." + RESET);
                    pause();
            }
        }
    }

    // Load existing household IDs into both BST implementations
private void loadHouseholdIDs() {

    for (Household household : householdService.getAllHouseholds()) {

        iterativeBST.insertIterative(household.getHouseholdId());

        recursiveBST.insertRecursive(household.getHouseholdId());
    }

    System.out.println(
            "Loaded " + householdService.getTotalHouseholds()
            + " household IDs into both BSTs.");
}
    private void bstOperationsMenu(boolean iterative) {

        BinarySearchTree bst = iterative ? iterativeBST : recursiveBST;

        String implementation = iterative ? "ITERATIVE" : "RECURSIVE";

        boolean back = false;

        while (!back) {

            System.out.println();
            System.out.println(GREEN
                    + "--------------------------------------------------");
            System.out.println("|       " + implementation
                    + " BINARY SEARCH TREE OPERATIONS       |");
            System.out.println("--------------------------------------------------"
                    + RESET);

            System.out.println("  [01] Insert Household ID");
            System.out.println("  [02] Search Household ID");
            System.out.println("  [03] Delete Household ID");
            System.out.println("  [04] Inorder Traversal");
            System.out.println("  [05] Preorder Traversal");
            System.out.println("  [06] Postorder Traversal");
            System.out.println("  [07] Count Total Household IDs");

            System.out.println();
            System.out.println(GREEN
                    + "--------------------------------------------------");
            System.out.println("  [00] Return to BST Selection");
            System.out.println("--------------------------------------------------"
                    + RESET);

            int choice = readInt("Select an option: ");

            switch (choice) {

                case 1:
                    insertID(bst, iterative);
                    break;

                case 2:
                    searchID(bst, iterative);
                    break;

                case 3:
                    deleteID(bst, iterative);
                    break;

                case 4:
                    System.out.println("\nInorder Traversal:");
                    if (iterative) {
                        bst.inorderIterative();
                    } else {
                        bst.inorderRecursive();
                    }
                    pause();
                    break;

                case 5:
                    System.out.println("\nPreorder Traversal:");
                    if (iterative) {
                        bst.preorderIterative();
                    } else {
                        bst.preorderRecursive();
                    }
                    pause();
                    break;

                case 6:
                    System.out.println("\nPostorder Traversal:");
                    if (iterative) {
                        bst.postorderIterative();
                    } else {
                        bst.postorderRecursive();
                    }
                    pause();
                    break;

                case 7:
                    int total = iterative
                            ? bst.countIterative()
                            : bst.countRecursive();

                    System.out.println(
                            "\nTotal Household IDs: " + total);
                    pause();
                    break;

                case 0:
                    back = true;
                    break;

                default:
                    System.out.println(
                            RED + "Invalid option. Please try again." + RESET);
                    pause();
            }
        }
    }

    private void insertID(BinarySearchTree bst, boolean iterative) {

        String id = readText("\nEnter Household ID: ");

        boolean inserted = iterative
                ? bst.insertIterative(id)
                : bst.insertRecursive(id);

        if (inserted) {
            System.out.println(
                    GREEN + "Household ID inserted successfully!" + RESET);
        } else {
            System.out.println(
                    RED + "Invalid or duplicate Household ID." + RESET);
        }

        pause();
    }

    private void searchID(BinarySearchTree bst, boolean iterative) {

        String id = readText("\nEnter Household ID to search: ");

        boolean found = iterative
                ? bst.searchIterative(id)
                : bst.searchRecursive(id);

        if (found) {
            System.out.println(
                    GREEN + "Household ID found in the BST." + RESET);
        } else {
            System.out.println(
                    RED + "Household ID not found." + RESET);
        }

        pause();
    }

    private void deleteID(BinarySearchTree bst, boolean iterative) {

        String id = readText("\nEnter Household ID to delete: ");

        boolean deleted = iterative
                ? bst.deleteIterative(id)
                : bst.deleteRecursive(id);

        if (deleted) {
            System.out.println(
                    GREEN + "Household ID deleted successfully!" + RESET);
        } else {
            System.out.println(
                    RED + "Household ID not found." + RESET);
        }

        pause();
    }

    private int readInt(String prompt) {

        while (true) {

            System.out.print(GREEN + prompt + RESET);

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(
                        RED + "Please enter a valid number." + RESET);
            }
        }
    }

    private String readText(String prompt) {

        while (true) {

            System.out.print(GREEN + prompt + RESET);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println(
                    RED + "Input cannot be empty." + RESET);
        }
    }

    private void pause() {
        System.out.println("\nPress ENTER to continue...");
        scanner.nextLine();
    }
}
