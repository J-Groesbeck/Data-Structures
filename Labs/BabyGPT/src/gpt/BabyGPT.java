package gpt;

import java.util.ArrayList;
import java.util.HashMap;
import edu.rutgers.cs112.LL.LLNode;

/**
 * BabyGPT is a simple text generator that creates sentences using graph
 * algorithms.
 * 
 * It uses the concept of a Markov Chain to generate sentences based on a
 * dictionary of words.
 * Each chain represents a valid sentence structure, and the words are connected
 * based on their types.
 * 
 * The graph is used to store the words, with directed edges representing valid
 * transitions between words of different types.
 * To generate a sentence, it uses Dijkstra's algorithm to find the most likely
 * path through the graph based on the frequency of words.
 */
public class BabyGPT {

    public static final String[][] SENTENCE_STRUCTURES = {
            { "Subject", "Verb", "Noun", "Adverb" }, // "cat runs food quickly"
            { "Subject", "Auxiliary", "Verb", "Preposition", "Noun" }, // "I don't agree with that"
            { "Subject", "Auxiliary", "Verb", "Noun" }, // "I don't like this"
            { "Subject", "Verb", "Preposition", "Noun" }, // "I agree with that"
            { "Subject", "Verb", "Noun" }, // "I like pizza"
            { "Subject", "Verb" }, // "I run"
            { "Subject", "Auxiliary", "Verb" }, // "I don't care"
            { "Subject", "Verb", "Adverb" } // "I agree completely"
    };

    private ArrayList<Word> allWords;
    private LLNode<Word>[] adjacencyList;

    /**
     * To complete this method, you will read each line of the given CSV file
     * 
     * Instantiate the allWords ArrayList<Word>
     * Create a HashMap<String, ArrayList<Word>>
     * Each key is a String (the type of word e.g., "Subject", "Verb", etc.)
     * The keys each correspond to an ArrayList of Word objects of that type
     *
     * Build a Word object from each line, then add it to the hash map in
     * its appropriate arraylist. Also add each Word to the allWords list.
     *
     * @param fileName CSV filename to read
     */
    public HashMap<String, ArrayList<Word>> buildDictionary(String fileName) {
        // WRITE YOUR CODE HERE
        StdIn.setFile(fileName);
        HashMap<String, ArrayList<Word>> map = new HashMap<String, ArrayList<Word>>();
        allWords = new ArrayList<>();
        while (!StdIn.isEmpty()) {
            String[] paramStrings = StdIn.readLine().split(",");
            Word w = new Word(paramStrings[0], Integer.parseInt(paramStrings[1]), paramStrings[2]);
            allWords.add(w);
            map.putIfAbsent(paramStrings[2], new ArrayList<>());
            map.get(paramStrings[2]).add(w);
        }
        return map;
    }

    /**
     * To complete this method, you will build a directed graph of words
     * The edges of this graph will be based on the sentence structures defined in
     * SENTENCE_STRUCTURES
     * 
     * For each sentence structure, iterate over the adjacent types (i.e. index i
     * and i+1) and
     * add directed edges from all words of type i to all words of type i+1.
     * 
     * You should use the wordsByType HashMap to get the list of words for each
     * type.
     * For each type, you should be connecting EVERY node of that type.
     * 
     * i.e. EVERY vertex of type "Subject" should have a directed edge to EVERY
     * vertex of type "Verb"
     * 
     * @param wordsByType
     */
    public void buildWordGraph(HashMap<String, ArrayList<Word>> wordsByType) {
        // WRITE YOUR CODE HERE
        adjacencyList = new LLNode[allWords.size()];
        for (int i = 0; i < SENTENCE_STRUCTURES.length; i++) {
            for (int j = 0; j < SENTENCE_STRUCTURES[i].length - 1; j++) {
                String fromType = SENTENCE_STRUCTURES[i][j];
                String toType = SENTENCE_STRUCTURES[i][j + 1];
                ArrayList<Word> fromWords = wordsByType.get(fromType);
                ArrayList<Word> toWords = wordsByType.get(toType);

                if (fromWords == null || toWords == null) {
                    continue;
                }

                for (Word fromWord : fromWords) {
                    int index = allWords.indexOf(fromWord);
                    if (index < 0 || index >= adjacencyList.length) {
                        continue;
                    }

                    LLNode<Word> head = adjacencyList[index];

                    for (Word toWord : toWords) {
                        boolean present = false;
                        for (LLNode<Word> ptr = head; ptr != null; ptr = ptr.getNext()) {
                            if (ptr.getData().equals(toWord)) {
                                present = true;
                                break;
                            }
                        }

                        if (!present) {
                            LLNode<Word> toAdd = new LLNode<Word>(toWord);
                            toAdd.setNext(head);
                            head = toAdd;
                        }
                    }

                    adjacencyList[index] = head;
                }
            }
        }
    }

    /**
     * Generates a sentence based on the given prompt.
     * 
     * This method chooses a starting word from the subjects,
     * randomized based on the hash code of the user prompt.
     * 
     * The sentence is constructed by traversing the graph in one of the
     * valid sentence structures defined in SENTENCE_STRUCTURES.
     * The traversal is done by finding the most likely next word based on the
     * frequency of words,
     * using dijkstra's algorithm to find the best path through the graph.
     * 
     * This is slightly randomized, so a wider variety of sentences are produced.
     * 
     * Note: this does not generate sentences which are related to the prompt at
     * all,
     * and is NOT how actual LLMs work. Instead, this is a simple text generator.
     * 
     * @param prompt
     * @return A random, but (mostly) valid sentence
     */
    public String generateMostLikelySentence(String prompt) {
        ArrayList<Word> subjects = new ArrayList<>();
        for (Word word : allWords) {
            if (word.getType().equals("Subject")) {
                subjects.add(word);
            }
        }

        Word startWord = (subjects.isEmpty()) ? null : subjects.get(Math.abs(prompt.hashCode()) % subjects.size());

        String[] chosenStructure = SENTENCE_STRUCTURES[Math.abs(startWord.hashCode()) % SENTENCE_STRUCTURES.length];
        StringBuilder sentence = new StringBuilder(startWord.getText());

        LLNode<Word> curr = adjacencyList[allWords.indexOf(startWord)];

        int pos = 1;
        while (pos < chosenStructure.length) {
            String expectedType = chosenStructure[pos++];

            Word bestWord = null;
            int bestScore = Integer.MIN_VALUE;

            while (curr != null) {
                if (curr.getData().getType().equals(expectedType)) {
                    int hashVariation = Math.abs((sentence.toString() + curr.getData().getText()).hashCode()) % 50;
                    int score = curr.getData().getFrequency() + hashVariation;

                    if (score > bestScore) {
                        bestScore = score;
                        bestWord = curr.getData();
                    }
                }
                curr = curr.getNext();
            }

            if (bestWord != null) {
                sentence.append(" ").append(bestWord.getText());
                curr = adjacencyList[allWords.indexOf(bestWord)];
            }
        }
        return sentence.toString();
    }

    public LLNode<Word>[] getAdjacencyList() {
        return adjacencyList;
    }
}