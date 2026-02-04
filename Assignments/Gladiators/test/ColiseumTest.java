import static org.junit.Assert.*;
import org.junit.*; 

import games.*;

/*
* This is a Java Test Class, which uses the JUnit package to create
* and run tests. You do NOT have to submit this class.
* 
* You can fill in these tests in order to evaluate your code. Writing tests
* is a crucial skill to have as a developer.
*/
public class ColiseumTest {

    @Test 
    public void testSetupCities(){

        //Write a test for the add method here
        Coliseum coliseum = new Coliseum();
        StdIn.setFile("input1.in");
        coliseum.setupCities();

        //Then use: assertTrue(arg1,arg2); to check the contents of the cities list 

        //REMOVE THIS STATEMENT WHEN YOU'VE IMPLEMENTED THE TEST
        fail("This test needs to be implemented before you can run it!");
    }

    @Test
    public void testSetupPeople(){

        //Write a test for the add method here
        Coliseum coliseum = new Coliseum();
        StdIn.setFile("input1.in");
        coliseum.setupCities();
        coliseum.setupPeople();

        //Then use: assertTrue(arg1,arg2); to check the contents of each cities populations (BOTH odd and even)

        //REMOVE THIS STATEMENT WHEN YOU'VE IMPLEMENTED THE TEST
        fail("This test needs to be implemented before you can run it!");
    }

    @Test   
    public void testAddCityToGame(){

        //Write a test for the add method here
        Coliseum coliseum = new Coliseum();
        coliseum.setupGladiators("input1.in");
        
        // Call addCityToGame here on a city from coliseum.getCities() 
        //Then use: assertTrue(arg1,arg2); to test the BST structure

        //REMOVE THIS STATEMENT WHEN YOU'VE IMPLEMENTED THE TEST
        fail("This test needs to be implemented before you can run it!");
    }

    @Test
    public void testFindCity(){
        //Write a test for the add method here
        Coliseum coliseum = new Coliseum();
        coliseum.setupGladiators("input1.in");
        
        // Add cities to the game BST here using addCityToGame
        // Then use: assertTrue(arg1,arg2); to check that findCity returns the correct city for a given city id

        //REMOVE THIS STATEMENT WHEN YOU'VE IMPLEMENTED THE TEST
        fail("This test needs to be implemented before you can run it!");
    }

    @Test
    public void testSelectDuelers(){
        //Write a test for the add method here
        Coliseum coliseum = new Coliseum();
        coliseum.setupGladiators("input1.in");

        // Add cities to the game BST here using addCityToGame
        // Then use: assertTrue(arg1,arg2); to check that selectDuelers returns the correct DuelPair

        //REMOVE THIS STATEMENT WHEN YOU'VE IMPLEMENTED THE TEST
        fail("This test needs to be implemented before you can run it!");
    }

    @Test
    public void testEliminateCity(){
        //Write a test for the add method here
        Coliseum coliseum = new Coliseum();
        coliseum.setupGladiators("input1.in");

        // Add cities to the game BST here using addCityToGame
        // Then, call eliminateCity on a city id
        // Then use: assertTrue(arg1,arg2); to check the BST structure after elimination

        //REMOVE THIS STATEMENT WHEN YOU'VE IMPLEMENTED THE TEST
        fail("This test needs to be implemented before you can run it!");
    }

    @Test
    public void testEliminateDueler(){
        //Write a test for the add method here
        Coliseum coliseum = new Coliseum();     
        coliseum.setupGladiators("input1.in");
        
        // Add cities to the game BST here using addCityToGame
        // Then, call selectDuelers to get a DuelPair
        // Then, call eliminateDueler on that DuelPair
        // Then use: assertTrue(arg1,arg2); to check the populations of the corresponding city
        // and possibly the BST structure if a city was eliminated

        //REMOVE THIS STATEMENT WHEN YOU'VE IMPLEMENTED THE TEST
        fail("This test needs to be implemented before you can run it!");
    }
}
