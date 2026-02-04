package crime;

import edu.rutgers.cs112.LL.LLNode;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;
import java.util.Arrays;

/**
 * Students will be analyzing cybercrime incident data using hash tables (with
 * separate chaining)
 * and linked lists to organize and query crime records efficiently. The theme
 * revolves around
 * parsing, storing, and analyzing real-world crime logs from Rutgers
 * University’s public
 * safety database: Daily Crime & Fire Safety Log.
 * 
 * @author Anna Lu
 * @author Krish Lenka
 */
public class RUCrimeDatabase {
    private LLNode<Incident>[] incidentTable; // Array of LLNodes
    private int totalIncidents;
    private static final double LOAD_FACTOR_THRESHOLD = 4.0;

    /**
     * Default constructor initializes the hash table with a size of 10.
     * The total number of incidents is set to zero.
     */
    public RUCrimeDatabase() {
        incidentTable = new LLNode[10];
        totalIncidents = 0;
    }

    /**
     * Adds a new incident to the hash table
     * 
     * @param incident An incident object which we will use to add to the hash
     *                 table:
     */
    public void addIncident(Incident incident) {
        // WRITE YOUR CODE HERE
        LLNode<Incident> incidentNode = new LLNode(incident);
        int index = hashFunction(incident.getIncidentNumber());
        LLNode<Incident> target = incidentTable[index];
        if (target != null) {
            incidentNode.setNext(target);
        }
        incidentTable[index] = incidentNode;
        totalIncidents++;
        if (totalIncidents / incidentTable.length >= LOAD_FACTOR_THRESHOLD) {
            rehash();
        }
    }

    /**
     * Reads the csv file, creates an Incident object for each line, and calls
     * addIncident().
     * 
     * @param filename Path to file containing incident data
     */
    public void buildIncidentTable(String inputfile) {
        // WRITE YOUR CODE HERE
        StdIn.setFile(inputfile);
        while (!StdIn.isEmpty()) {
            String[] reportData = StdIn.readLine().split(",");
            Incident report = new Incident(reportData[0], reportData[1], reportData[2], reportData[3], reportData[4],
                    reportData[5], reportData[6], Category.fromString(reportData[1]));
            addIncident(report);
        }
    }

    /**
     * Rehashes the incident groups in the hash table.
     * This is called when the load factor exceeds a certain threshold.
     */
    public void rehash() {
        // WRITE YOUR CODE HERE
        LLNode<Incident>[] ogTable = incidentTable;
        incidentTable = new LLNode[ogTable.length * 2];
        totalIncidents = 0;
        for (int i = 0; i < ogTable.length; i++) {
            LLNode<Incident> ptr = ogTable[i];
            while (ptr != null) {
                addIncident(ptr.getData());
                ptr = ptr.getNext();
            }
        }
    }

    /**
     * Deletes an incident based on its incident number.
     * 
     * @param incidentNumber The incident number of the incident to delete
     */
    public void deleteIncident(String incidentNumber) {
        // WRITE YOUR CODE HERE
        int index = hashFunction(incidentNumber);
        LLNode<Incident> ptr = incidentTable[index];
        LLNode<Incident> prev = null;
        while (ptr != null) {
            if (ptr.getData().getIncidentNumber().equals(incidentNumber)) {
                if (prev == null) {
                    incidentTable[index] = ptr.getNext();
                } else {
                    prev.setNext(ptr.getNext());
                }
                ptr.setNext(null);
                totalIncidents--;
                break;
            }
            prev = ptr;
            ptr = ptr.getNext();
        }
    }

    /**
     * Iterates over another RUCrimeDatabase's incident table, and adds its
     * incidents
     * to this table IF they do not already exist.
     * 
     * @param other RUCrimeDatabase to copy new incidents from
     */
    public void join(RUCrimeDatabase other) {
        // WRITE YOUR CODE HERE
        LLNode<Incident>[] otherTable = other.getIncidentTable();
        for (int i = 0; i < otherTable.length; i++) {
            LLNode<Incident> ptr = otherTable[i];
            while (ptr != null) {
                LLNode<Incident> ptr2 = incidentTable[hashFunction(ptr.getData().getIncidentNumber())];
                boolean alrExist = false;
                while (ptr2 != null) {
                    if (ptr.getData().equals(ptr2.getData())) {
                        alrExist = true;
                    }
                    ptr2 = ptr2.getNext();
                }
                if (!alrExist) {
                    addIncident(ptr.getData());
                }
                ptr = ptr.getNext();
            }
        }
    }

    /**
     * Returns a list of the top K locations with the most incidents
     * If K > numLocations, return all locations
     * 
     * @return ArrayList<String> containing the top K locations
     */
    public ArrayList<String> topKLocations(int K) {
        // WRITE YOUR CODE HERE
        String[] locations = {"ACADEMIC", "CAMPUS SERVICES", "OTHER", "PARKING LOT", "RECREATION", "RESIDENTIAL", "STREET/ROADWAY"};
        int[] counts = new int[locations.length];
        
        for (LLNode<Incident> i : incidentTable) {
            LLNode<Incident> ptr = i;
            while (ptr != null) {
                for(int j = 0; j < locations.length; j++) {
                    if(locations[j].equals(ptr.getData().getGeneralLocation())) {
                        counts[j]++;
                    }
                }
                ptr = ptr.getNext();
            }
        }
        
        Integer[] indices = new Integer[locations.length];
        for (int i = 0; i < indices.length; i++) {
            indices[i] = i;
        }
        Arrays.sort(indices, (a, b) -> counts[b] - counts[a]);
        
        ArrayList<String> topKArrayList = new ArrayList<>();
        for (int i = 0; i < Math.min(K, locations.length); i++) {
            topKArrayList.add(locations[indices[i]]);
        }
        
        return topKArrayList;
    }

    /**
     * Returns the percentage of incidents for every category.
     * Categories: Property, Violent,
     * Mischief, Trespass, or Other
     * 
     * @return A HashMap<Category, Double> with percentage of incidents of each
     *         category
     */
    public HashMap<Category, Double> natureBreakdown() {
        // WRITE YOUR CODE HERE
        HashMap<Category, Double> map = new HashMap<Category, Double>();
        map.put(Category.PROPERTY, 0.0);
        map.put(Category.VIOLENT, 0.0);
        map.put(Category.MISCHIEF, 0.0);
        map.put(Category.TRESPASS, 0.0);
        map.put(Category.OTHER, 0.0);
        for (LLNode<Incident> i : incidentTable) {
            LLNode<Incident> ptr = i;
            while (ptr != null) {
                Category c = ptr.getData().getCategory();
                map.put(c, map.get(c) + 1);
                ptr = ptr.getNext();
            }
        }
        map.put(Category.PROPERTY, 100 * (map.get(Category.PROPERTY) / totalIncidents));
        map.put(Category.VIOLENT, 100 * (map.get(Category.VIOLENT) / totalIncidents));
        map.put(Category.MISCHIEF, 100 * (map.get(Category.MISCHIEF) / totalIncidents));
        map.put(Category.TRESPASS, 100 * (map.get(Category.TRESPASS) / totalIncidents));
        map.put(Category.OTHER, 100 * (map.get(Category.OTHER) / totalIncidents));
        return map;
    }

    // Given methods
    /**
     * DO NOT MODIFY THIS METHOD.
     * Returns the hash table array for inspection/testing
     * 
     * @return The array of LLNode<IncidentGroup> representing the hash table
     */
    public LLNode<Incident>[] getIncidentTable() {
        return incidentTable;
    }

    public void setIncidentTable(LLNode<Incident>[] incidentTable) {
        this.incidentTable = incidentTable;
    }

    public int numberOfIncidents() {
        return totalIncidents;
    }

    /**
     * DO NOT MODIFY THIS METHOD.
     * Returns the index in the hash table for a given incident number.
     * 
     * @return The index in the hash table for the incident number
     * @param incidentNumber The incident number to hash
     */
    private int hashFunction(String incidentNumber) {
        String last5Digits = incidentNumber.substring(Math.max(0, incidentNumber.length() - 5));
        int val = Integer.parseInt(last5Digits) % incidentTable.length;
        // System.out.println("Hashing incident number: " + last5Digits + " val: " +
        // val);
        return val;
    }

}