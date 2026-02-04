import static org.junit.Assert.*;
import org.junit.*;

import triage.ERTriage;
import triage.Patient;

/*
 * This is a Java Test Class, which uses the JUnit package to create
 * and run tests. You do NOT have to submit this class.
 * 
 * You can fill in these tests in order to evaluate your code. Writing tests
 * is a crucial skill to have as a developer.
 */
public class ERTriageTest {

    @Test 
    public void testInsert(){
        // Write a test for the add method here

        ERTriage pq = new ERTriage();
        
        // Insert multiple Patients into the priority queue
        // Then use pq.getERArray() to verify that the heap order is maintained
    }

    @Test
    public void testDeleteMin(){
        // Write a test for the dequeue method here

        ERTriage pq = new ERTriage();
        
        // Insert multiple Patients into the priority queue
        // Then perform a series of deletions
        // Check that each subsequent deletion returns the Patient with the next lowest GCS score

        
    }    
}
