package test;

import static org.junit.Assert.*;

import org.junit.Test;

import code.*;

/**
 * This class tests the methods from the classes in the 'code' package.
 * 
 * You need to add test cases to the methods below for each, to fully
 * cover all branches in the code.
 */
public class CodeTest {

    @Test
    public void testFizzBuzz() {
        FizzBuzz f = new FizzBuzz(); // Do not remove - counts for test coverage.
        // WRITE YOUR TESTS HERE
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzz(15));
        assertEquals("Buzz", FizzBuzz.fizzBuzz(10));
        assertEquals("Fizz", FizzBuzz.fizzBuzz(6));
        assertEquals("" + 7, FizzBuzz.fizzBuzz(7));
    }

    @Test
    public void testBinarySearch() {
        BinarySearch f = new BinarySearch(); // Do not remove - counts for test coverage.
        // WRITE YOUR TESTS HERE
        int[] arr = new int[] { 1, 2, 3, 4, 5 };
        assertEquals(2, BinarySearch.binarySearch(arr, 3));
        assertEquals(3, BinarySearch.binarySearch(arr, 4));
        assertEquals(0, BinarySearch.binarySearch(arr, 1));
        assertEquals(-1, BinarySearch.binarySearch(arr, 7));
    }

    @Test
    public void testIsPalindrome() {
        Palindrome p = new Palindrome(); // Do not remove - counts for test coverage.
        // WRITE YOUR TESTS HERE
        assertEquals(true, Palindrome.isPalindrome("racecar"));
        assertEquals(false, Palindrome.isPalindrome("pneumonoultramicroscopicsilicovolcanoconiosis"));
        assertEquals(false, Palindrome.isPalindrome(null));
        assertEquals(true, Palindrome.isPalindrome("I"));
        assertEquals(true, Palindrome.isPalindrome(""));
    }

    @Test
    public void testFactorial() {
        Factorial p = new Factorial(); // Do not remove - counts for test coverage.
        // WRITE YOUR TESTS HERE
        assertEquals(-1, Factorial.factorial(-7));
        assertEquals(1, Factorial.factorial(0));
        assertEquals(24, Factorial.factorial(4));
        assertEquals(6, Factorial.factorial(3));
    }

    @Test
    public void testMaxInArray() {
        MaxInArray p = new MaxInArray(); // Do not remove - counts for test coverage.
        // WRITE YOUR TESTS HERE
        int[] arr1 = new int[0];
        assertEquals(Integer.MIN_VALUE, MaxInArray.maxInArray(arr1));
        int[] arr2 = { 8 };
        assertEquals(arr2[0], MaxInArray.maxInArray(arr2));
        int[] arr3 = { -7, -5, -2, -9, -3 };
        assertEquals(-2, MaxInArray.maxInArray(arr3));
        int[] arr4 = { 12, 5, 17, 10, 6 };
        assertEquals(17, MaxInArray.maxInArray(arr4));
        int[] arr5 = { 13, -12, 8, 4, -5 };
        assertEquals(13, MaxInArray.maxInArray(arr5));
    }

}
