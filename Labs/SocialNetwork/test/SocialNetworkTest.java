package test; 

import java.util.ArrayList;
import static org.junit.Assert.*;
import org.junit.*;
import graph.*;

/**
 * This is a JUnit test class for SocialNetwork
 * You can use the below test stubs to test your methods, or try out specific cases
 */
public class SocialNetworkTest { 

    @Test
    public void testAddProfile() { 
        // create a SocialNetwork instance
        // call addProfile multiple times with different information
        // then use assertions to verify that the profiles were added correctly
    }

    @Test
    public void testAddFriend() {
        // create a SocialNetwork instance 
        // add two profiles to the network
        // call setFriend to make them friends, and use assertions to verify that they are now friends (undirected)
        // call setFriend to unfriend them, and use assertions to verify that they are no longer friends (undirected)
    }

    @Test 
    public void testAllFriends(){
        // create a SocialNetwork instance
        // add multiple profiles to the network
        // set some of them as friends
        // call allFriends on a profile and use assertions to verify that the returned list is correct
    }
    @Test
    public void testSearchFriend(){
        // create a SocialNetwork instance
        // add two profiles to the network
        // set them as friends
        // call searchFriend and use assertions to verify that it returns true
        // unfriend them
        // call searchFriend and use assertions to verify that it returns false
    }   
}
