package graph;

import java.util.ArrayList;

/**
 * CS112 Graph Lab
 * 
 * Implement the addProfile(), searchFriend(), allFriends() addFriend() using an
 * adjacency matrix
 * based representation of an undirected graph
 * 
 * @author Juliania Shyprykevych
 * @author Pooja Kedia
 * @author Matthew Specht
 */
public class SocialNetwork {

    public ArrayList<Profile> profiles;
    public boolean[][] graph;

    public SocialNetwork() {
        this.profiles = new ArrayList<>();
        this.graph = new boolean[0][0];
    }

    public void addProfile(Profile newProfile) {
        // WRITE YOUR CODE HERE
        if (!profiles.contains(newProfile)) {
            profiles.add(newProfile);
            int size = graph.length;
            boolean[][] newGraph = new boolean[size + 1][size + 1];
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    newGraph[i][j] = graph[i][j];
                }
            }
            graph = newGraph;
        }
    }

    public void setFriend(Profile primaryUser, Profile friend, boolean areFriends) {
        // WRITE YOUR CODE HERE
        int i = profiles.indexOf(primaryUser);
        int j = profiles.indexOf(friend);

        if (i != -1 && j != -1) {
            graph[i][j] = areFriends;
            graph[j][i] = areFriends;
        }

    }

    public boolean searchFriend(Profile primaryUser, Profile friendLookup) {
        // WRITE YOUR CODE HERE
        int i = profiles.indexOf(primaryUser);
        int j = profiles.indexOf(friendLookup);
        if (i != -1 && j != -1 && graph[i][j]) {
            return true;
        }
        return false;
    }

    public ArrayList<Profile> allFriends(Profile primaryUser) {
        // WRITE YOUR CODE HERE
        ArrayList<Profile> friends = new ArrayList<Profile>();
        int i = profiles.indexOf(primaryUser);
        if (i != -1) {
            for (int j = 0; j < graph[i].length; j++) {
                if (graph[i][j]) {
                    friends.add(profiles.get(j));
                }
            }
        }
        return friends;
    }
}
