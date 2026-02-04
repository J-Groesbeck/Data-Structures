package games;

import java.util.ArrayList;

import edu.rutgers.cs112.BST.BSTNode;

/**
 * This class contains methods to represent a Coliseum in Gladiators.
 * It manages cities, people, and the duel process.
 * 
 * @author Kal Pandit
 * @author Maksims Kurjanovics Kravcenko
 * @author Pranay Roni
 */
public class Coliseum {

    private ArrayList<City> cities; // all cities in Gladiators.
    private BSTNode<City> game; // root of the BST. The BST contains cities that are still in the game.

    /**
     * Default constructor, initializes an empty list of cities.
     */
    public Coliseum() {
        cities = new ArrayList<>();
        game = null;
    }

    /**
     * Sets up Gladiators, the universe in which the duels takes place.
     * Reads cities and people from the input file.
     * 
     * @param filename will be provided by client to read from using StdIn
     */
    public void setupGladiators(String filename) {
        StdIn.setFile(filename); // open the file - done only once here
        setupCities();
        setupPeople();
    }

    /**
     * Reads the following from input file:
     * - Number of cities
     * - city IDs
     * Add cities into the cities ArrayList in order of appearance.
     */
    public void setupCities() {
        // WRITE YOUR CODE HERE
        int num = StdIn.readInt();
        for (int i = 0; i < num; i++) {
            City temp = new City(StdIn.readInt());
            cities.add(temp);
        }
    }

    /**
     * Reads the following from input file:
     * Number of people
     * Space-separated: first name, last name, birth month (1-12), age, city id,
     * effectiveness
     * 
     * You should add each person to the corresponding city based on their city id.
     * If the person's birth month is odd, add to oddPopulation, else add to
     * evenPopulation.
     */
    public void setupPeople() {
        // WRITE YOUR CODE HERE
        int num = StdIn.readInt();
        for (int i = 0; i < num; i++) {
            Person temp = new Person(StdIn.readString(), StdIn.readString(), StdIn.readInt(), StdIn.readInt(),
                    StdIn.readInt(), StdIn.readInt());
            int index = 0;
            for (int j = 0; j < cities.size(); j++) {
                if (temp.getCityNumber() == cities.get(j).getCityNumber()) {
                    index = j;
                    break;
                }
            }
            if (temp.getBirthMonth() % 2 == 0) {
                cities.get(index).addEvenPerson(temp);
            } else {
                cities.get(index).addOddPerson(temp);
            }
        }
    }

    /**
     * Adds a city to the game BST.
     * If the city is already added, do nothing
     * 
     * @param newCity the city we wish to add
     */
    public void addCityToGame(City newCity) {
        // WRITE YOUR CODE HERE
        BSTNode<City> cityNode = new BSTNode<City>(newCity);
        if (game == null) {
            game = cityNode;
            return;
        }
        BSTNode<City> ptr = game;
        while (ptr != null) {
            if (cityNode.getData().getCityNumber() < ptr.getData().getCityNumber()) {
                if (ptr.getLeft() != null) {
                    ptr = ptr.getLeft();
                } else {
                    ptr.setLeft(cityNode);
                    return;
                }
            } else {
                if (ptr.getRight() != null) {
                    ptr = ptr.getRight();
                } else {
                    ptr.setRight(cityNode);
                    return;
                }
            }
        }
    }

    /**
     * Searches for a city inside of the BST given the city id.
     * 
     * @param id the city to search
     * @return the city if found, null if not found
     */
    public City findCity(int id) {
        // WRITE YOUR CODE HERE
        BSTNode<City> ptr = game;
        while (ptr != null) {
            if (id == ptr.getData().getCityNumber()) {
                return ptr.getData();
            } else if (id < ptr.getData().getCityNumber()) {
                ptr = ptr.getLeft();
            } else {
                ptr = ptr.getRight();
            }
        }
        return null;
    }

    /**
     * Selects two duelers from the tree, according to a series of selection rules.
     * View the assignment description for exact implementation details.
     * 
     * @return the pair of dueler retrieved from this method.
     */
    public DuelPair selectDuelers() {
        // WRITE YOUR CODE HERE
        Person oddWarrior = findYoungOdd(game);
        Person evenWarrior = findYoungEven(game, oddWarrior);
        if (oddWarrior == null) {
            oddWarrior = findOdd(game, evenWarrior);
        }
        if (evenWarrior == null) {
            evenWarrior = findEven(game, oddWarrior);
        }
        DuelPair pair = new DuelPair();
        if (oddWarrior != null) {
            pair.setPerson1(oddWarrior);
        }
        if (evenWarrior != null) {
            pair.setPerson2(evenWarrior);
        }
        return pair;
    }

    private Person findYoungOdd(BSTNode<City> ptr) {
        if (ptr == null) {
            return null;
        }

        ArrayList<Person> oddPop = ptr.getData().getOddPopulation();
        for (int i = 0; i < oddPop.size(); i++) {
            if (oddPop.get(i).isYoungWarrior()) {
                return oddPop.remove(i);
            }
        }

        Person leftResult = findYoungOdd(ptr.getLeft());
        if (leftResult != null) {
            return leftResult;
        } else {
            return findYoungOdd(ptr.getRight());
        }
    }

    private Person findYoungEven(BSTNode<City> ptr, Person opponent) {
        if (ptr == null) {
            return null;
        }
        if (opponent == null || ptr.getData().getCityNumber() != opponent.getCityNumber()) {
            ArrayList<Person> evenPop = ptr.getData().getEvenPopulation();
            for (int i = 0; i < evenPop.size(); i++) {
                if (evenPop.get(i).isYoungWarrior()) {
                    return evenPop.remove(i);
                }
            }
        }

        Person leftResult = findYoungEven(ptr.getLeft(), opponent);
        if (leftResult != null) {
            return leftResult;
        } else {
            return findYoungEven(ptr.getRight(), opponent);
        }
    }

    private Person findOdd(BSTNode<City> ptr, Person opponent) {
        if (ptr == null) {
            return null;
        }
        if (opponent == null || ptr.getData().getCityNumber() != opponent.getCityNumber()) {
            ArrayList<Person> oddPop = ptr.getData().getOddPopulation();
            if (oddPop.size() > 0) {
                int index = StdRandom.uniform(oddPop.size());
                return oddPop.remove(index);
            }
        }

        Person leftResult = findOdd(ptr.getLeft(), opponent);
        if (leftResult != null) {
            return leftResult;
        } else {
            return findOdd(ptr.getRight(), opponent);
        }
    }

    private Person findEven(BSTNode<City> ptr, Person opponent) {
        if (ptr == null) {
            return null;
        }
        if (opponent == null || ptr.getData().getCityNumber() != opponent.getCityNumber()) {
            ArrayList<Person> evenPop = ptr.getData().getEvenPopulation();
            if (evenPop.size() > 0) {
                int index = StdRandom.uniform(evenPop.size());
                return evenPop.remove(index);
            }
        }

        Person leftResult = findEven(ptr.getLeft(), opponent);
        if (leftResult != null) {
            return leftResult;
        } else {
            return findEven(ptr.getRight(), opponent);
        }
    }

    /**
     * Removes a city from the BST given the city id.
     * 
     * @param id the city to eliminate
     */
    public void eliminateCity(int id) {
        // WRITE YOUR CODE HERE
        game = eliminationRecursion(game, id);
    }

    private BSTNode<City> eliminationRecursion(BSTNode<City> ptr, int id) {
        if (ptr == null) {
            return null;
        } else if (ptr.getData().getCityNumber() > id) {
            ptr.setLeft(eliminationRecursion(ptr.getLeft(), id));
        } else if (ptr.getData().getCityNumber() < id) {
            ptr.setRight(eliminationRecursion(ptr.getRight(), id));
        } else {
            if (ptr.getLeft() == null && ptr.getRight() == null) {
                return null;
            } else if (ptr.getLeft() == null) {
                return ptr.getRight();
            } else if (ptr.getRight() == null) {
                return ptr.getLeft();
            } else {
                BSTNode<City> min = findMin(ptr.getRight());
                BSTNode<City> temp = new BSTNode<City>(min.getData());
                ptr.setRight(eliminationRecursion(ptr.getRight(), temp.getData().getCityNumber()));
                temp.setLeft(ptr.getLeft());
                temp.setRight(ptr.getRight());
                return temp;
            }
        }
        return ptr;
    }

    private BSTNode<City> findMin(BSTNode<City> ptr) {
        while (ptr.getLeft() != null) {
            ptr = ptr.getLeft();
        }
        return ptr;
    }

    /**
     * Eliminates a dueler from a pair of duelers.
     * - Both duelers in the DuelPair argument given will duel
     * - Winner gets added back to their city
     * - If a cities odd OR even population is empty, eliminate it from the game
     * 
     * @param pair of persons to fight each other.
     */
    public void eliminateDueler(DuelPair pair) {
        // WRITE YOUR CODE HERE
        if (pair.getPerson1() == null && pair.getPerson2() == null) {
            return;
        }
        if (pair.getPerson1() == null) {
            findCity(pair.getPerson2().getCityNumber()).getEvenPopulation().add(pair.getPerson2());
            return;
        }
        if (pair.getPerson2() == null) {
            findCity(pair.getPerson1().getCityNumber()).getOddPopulation().add(pair.getPerson1());
            return;
        }
        Person winner = pair.getPerson1().duel(pair.getPerson2());
        City winnerCity = findCity(winner.getCityNumber());
        ArrayList<Person> population;

        if (winner.equals(pair.getPerson1())) {
            population = winnerCity.getOddPopulation();
        } else {
            population = winnerCity.getEvenPopulation();
        }
        population.add(winner);

        City city1 = findCity(pair.getPerson1().getCityNumber());
        City city2 = findCity(pair.getPerson2().getCityNumber());

        if (city1.getOddPopulation().isEmpty()) {
            eliminateCity(city1.getCityNumber());
        }
        if (city2.getEvenPopulation().isEmpty()) {
            eliminateCity(city2.getCityNumber());

        }
    }

    /**
     * ***** DO NOT REMOVE OR UPDATE this method *********
     * 
     * Obtains the list of cities for the Driver.
     * 
     * @return the ArrayList of cities for selection
     */
    public ArrayList<City> getCities() {
        return this.cities;
    }

    /**
     * ***** DO NOT REMOVE OR UPDATE this method *********
     * 
     * Returns the root of the BST
     */
    public BSTNode<City> getRoot() {
        return game;
    }
}