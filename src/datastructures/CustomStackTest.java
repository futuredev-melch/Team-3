
package tests;

import classes.ShelterAssignment;
import datastructures.CustomStack;

public class CustomStackTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       CUSTOM STACK TESTS");
        System.out.println("======================================");

        testNewStackIsEmpty();
        testPushAssignment();
        testPopAssignment();
        testLIFOOrder();
        testPeekAssignment();
        testPopFromEmptyStack();
        testPeekFromEmptyStack();
        testSearchExistingAssignment();
        testSearchMissingAssignment();
        testSearchInvalidID();
        testPushNull();

        System.out.println("\n======================================");
        System.out.println("             TEST RESULTS");
        System.out.println("======================================");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total : " + (passed + failed));
        System.out.println("======================================");
    }

    private static ShelterAssignment createAssignment(String id) {
        return new ShelterAssignment(
                id,
                "HH001",
                "SH001",
                4
        );
    }

    private static void check(String testName, boolean condition) {

        if (condition) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }

    private static void testNewStackIsEmpty() {

        CustomStack stack = new CustomStack();

        check("New stack is empty", stack.isEmpty());
        check("New stack has size zero", stack.size() == 0);
    }

    private static void testPushAssignment() {

        CustomStack stack = new CustomStack();
        ShelterAssignment assignment = createAssignment("AS001");

        stack.push(assignment);

        check("Push increases stack size", stack.size() == 1);
        check("Stack is not empty after push", !stack.isEmpty());
        check("Pushed assignment is at the top",
                stack.peek() == assignment);
    }

    private static void testPopAssignment() {

        CustomStack stack = new CustomStack();
        ShelterAssignment assignment = createAssignment("AS002");

        stack.push(assignment);

        ShelterAssignment removed = stack.pop();

        check("Pop returns the correct assignment",
                removed == assignment);
        check("Pop decreases stack size", stack.size() == 0);
        check("Stack becomes empty after pop", stack.isEmpty());
    }

    private static void testLIFOOrder() {

        CustomStack stack = new CustomStack();

        ShelterAssignment first = createAssignment("AS003");
        ShelterAssignment second = createAssignment("AS004");
        ShelterAssignment third = createAssignment("AS005");

        stack.push(first);
        stack.push(second);
        stack.push(third);

        check("LIFO: third assignment pops first",
                stack.pop() == third);

        check("LIFO: second assignment pops next",
                stack.pop() == second);

        check("LIFO: first assignment pops last",
                stack.pop() == first);
    }

    private static void testPeekAssignment() {

        CustomStack stack = new CustomStack();
        ShelterAssignment assignment = createAssignment("AS006");

        stack.push(assignment);

        ShelterAssignment viewed = stack.peek();

        check("Peek returns the top assignment",
                viewed == assignment);

        check("Peek does not remove the assignment",
                stack.size() == 1);
    }

    private static void testPopFromEmptyStack() {

        CustomStack stack = new CustomStack();

        check("Pop from empty stack returns null",
                stack.pop() == null);

        check("Empty stack remains empty after pop",
                stack.isEmpty());
    }

    private static void testPeekFromEmptyStack() {

        CustomStack stack = new CustomStack();

        check("Peek from empty stack returns null",
                stack.peek() == null);

        check("Peek does not change empty stack size",
                stack.size() == 0);
    }

    private static void testSearchExistingAssignment() {

        CustomStack stack = new CustomStack();

        ShelterAssignment assignment = createAssignment("AS007");

        stack.push(assignment);

        check("Search finds existing assignment",
                stack.search("AS007") == assignment);

        check("Search is case-insensitive",
                stack.search("as007") == assignment);
    }

    private static void testSearchMissingAssignment() {

        CustomStack stack = new CustomStack();

        stack.push(createAssignment("AS008"));

        check("Search returns null for missing assignment",
                stack.search("AS999") == null);
    }

    private static void testSearchInvalidID() {

        CustomStack stack = new CustomStack();

        stack.push(createAssignment("AS009"));

        check("Search with null ID returns null",
                stack.search(null) == null);

        check("Search with blank ID returns null",
                stack.search("   ") == null);
    }

    private static void testPushNull() {

        CustomStack stack = new CustomStack();

        boolean exceptionThrown = false;

        try {
            stack.push(null);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }

        check("Push null throws IllegalArgumentException",
                exceptionThrown);

        check("Invalid push does not change stack size",
                stack.size() == 0);
    }
}
