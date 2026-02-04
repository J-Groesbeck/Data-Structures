package triage;

import edu.rutgers.cs112.Comparable112;

public class Patient extends Comparable112<Patient> {

    private String name;
    private int GCS;

    /**
     * Constructor which initalizes the Patient node for the min heap
     */
    public Patient(String inName, int inGCS) {
        name = inName;
        GCS = inGCS;
    }

    public String getName() {
        return this.name;
    }

    public int getGCS() {
        return this.GCS;
    }

    public int compareTo(Patient p) {

        if (this.getGCS() < p.getGCS()) {
            return -1; // the GCS is less than the GCS it's being comparedTo
        } else if (this.getGCS() > p.getGCS()) {
            return 1;
        } else {
            // use name as tiebreaker if GCS is equal
            return this.getName().compareTo(p.getName());
        }
    }

    public boolean equals(Object o) {
        if (o instanceof Patient) {
            Patient p = (Patient) o;
            return (this.getName().equals(p.getName())) && (this.getGCS() == p.getGCS());
        }
        return false;
    }

    public String toString() {
        return "Patient{name=" + this.getName() + ", gcs=" + this.getGCS() + "}";

    }

}
