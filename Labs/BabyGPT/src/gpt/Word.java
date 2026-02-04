package gpt;

import edu.rutgers.cs112.Comparable112;

public class Word extends Comparable112<Word> {
    private String text;
    private int frequency;
    private String type;  // Added: grammatical type (Subject, Verb, etc.)

    public Word(String text, int frequency, String type) {
        this.text = text;
        this.frequency = frequency;
        this.type = type;
    }

    @Override
    public int compareTo(Word other) {
        return this.text.compareTo(other.text);
    }

    @Override
    public String toString() {
        return text;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Word)) return false;
        Word other = (Word) obj;
        return this.text.equals(other.text);
    }

    public String getText() {
        return text;
    }

    public int getFrequency() {
        return frequency;
    }
    
    public String getType() {
        return type;
    }
}
