package seng201.team0.race;

import java.util.ArrayList;

public class Leaderboard {
    private final ArrayList<String> names;
    private final ArrayList<Double> times;
    private final int listSize;

    /**
     * Constructs a Leaderboard with a list for names and times.
     * @param names an ArrayList of competitor usernames
     * @param times an ArrayList of finish times corresponding to each username
     * @throws RuntimeException throws an exception if the names and times ArrayList.size()'s don't match.
     */
    public Leaderboard(ArrayList<String> names, ArrayList<Double> times) throws RuntimeException {
        this.names = names;
        this.times = times;

        if (names.size() != times.size()) {
            throw new RuntimeException("There should be as many names as there are times!");
        }
        this.listSize = names.size();
    }

    /**
     * Returns the total number of entries in the leaderboard.
     * @return an integer representing how many name-time pairs are stored
     */
    public int size() {
        return listSize;
    }

    /**
     * Retrieves the finish time at the specified index.
     * @param index the index of the desired time
     * @return the finish time as a double
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public double getTime(int index) {
        return times.get(index);
    }

    /**
     * Retrieves the finish time for the given  username.
     * @param username the username
     * @return the finish time corresponding to the provided username
     * @throws IndexOutOfBoundsException if the username is not found in the list
     */
    public double getTime(String username) {
        return times.get(names.indexOf(username));
    }

    /**
     * Retrieves the competitor's username at the specified index.
     * @param index the index of the desired name
     * @return the username as a String
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public String getUsername(int index) {
        return names.get(index);
    }
}
