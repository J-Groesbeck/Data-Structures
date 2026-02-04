import static org.junit.Assert.*;
import org.junit.*;

import tree.Lanternflies;

/**
* This is a Java Test Class, which uses the JUnit package to create
* and run tests. You do NOT have to submit this class.
* 
* You can fill in these tests in order to evaluate your code. Writing tests
* is a crucial skill to have as a developer.
*/
public class LanternfliesTest {

    @Test 
    public void testAdd(){

        //Write a test for the add method here
        Lanternflies BST = new Lanternflies();
        
        // First, we add the following heat signature onto the tree.
        int testheatSignature = 23;
        BST.add(testheatSignature);
        int checkRoot = BST.getRoot().getData().getHeatSignature();

        //Then use: assertTrue(arg1,arg2);
        // Replace arg1 with checkRoot and arg2 with testheatSignature

        //REMOVE THIS STATEMENT WHEN YOU'VE IMPLEMENTED THE TEST
        fail("This test needs to be implemented before you can run it!");

    }

    @Test 
    public void testRemove(){
        //Write a test for the remove method here
        Lanternflies BST = new Lanternflies();

        //To test remove, first add one heat signature then remove it.
        //Since only one heat signature has been added, tha heat signauture will the root
        //Then removing it, should leave the root null;
        int testheatSignature = 23;
        BST.add(testheatSignature);
        BST.remove(testheatSignature);

        // Then use: assertTrue(arg1,arg2);
        // Replace arg1 with BST.getRoot() and arg2 with null

        //REMOVE THIS STATEMENT WHEN YOU'VE IMPLEMENTED THE TEST
        fail("This test needs to be implemented before you can run it!");
    }

}
