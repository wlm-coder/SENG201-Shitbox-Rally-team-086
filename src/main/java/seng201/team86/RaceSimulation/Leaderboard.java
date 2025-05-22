package seng201.team86.RaceSimulation;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Leaderboard is a fancy sorted listed for storing a list of usernames, times, and reason for finish.
 */
public class Leaderboard {
    private final ArrayList<BoardPlacement> placements;
    private int listSize;

    public Leaderboard() {
        this.placements = new ArrayList<>();
        this.listSize = 0;
    }


    /**
     * Constructs a Leaderboard with a list for names and times.
     *
     * @param names an ArrayList of competitor usernames
     * @param times an ArrayList of finish times corresponding to each username
     * @throws RuntimeException throws an exception if the names and times ArrayList.size()'s don't match.
     */
    public Leaderboard(ArrayList<String> names, ArrayList<Double> times, ArrayList<String> reasons) throws RuntimeException {
        this.placements = new ArrayList<BoardPlacement>();
        if ((names.size() != times.size())&&(names.size() != reasons.size())) {
            throw new RuntimeException("There should be as many names as there are times!");
        }
        for (int i = 0; i < names.size(); i++) {
            addUserTime(names.get(i), times.get(i), reasons.get(i));
        }
        this.listSize = names.size();
    }

//    public Leaderboard(ArrayList<String> names, ArrayList<Double> times) throws RuntimeException {
//        this(names, times, new ArrayList<String>());
//    }



    /**
     * Returns the total number of entries in the leaderboard.
     *
     * @return an integer representing how many name-time pairs are stored
     */
    public int size() {
        return listSize;
    }

    /**
     * Retrieves the finish time at the specified index.
     *
     * @param index the index of the desired time
     * @return the finish time as a double
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public double getTime(int index) {
        return placements.get(index).time;
    }

    /**
     * Retrieves the finish time for the given  username.
     *
     * @param username the username
     * @return the finish time corresponding to the provided username
     * @throws IndexOutOfBoundsException if the username is not found in the list
     */
    public double getTime(String username) {
        return getTime(getIndexOfUsername(username));
    }

    /**
     * Retrieves the competitor's username at the specified index.
     *
     * @param index the index of the desired name
     * @return the username as a String
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public String getUsername(int index) {
        return placements.get(index).username;
    }

    /**
     * Get the index where a username is stored in the leaderboard
     *
     * @param username The username to be checked
     * @return the index as an integer
     */
    public int getIndexOfUsername(String username) {
        int foundIndex = -1;
        for (int i = 0; i < listSize; i++) {
            if (placements.get(i).username.equals(username)) {
                foundIndex = i;
            }
        }
        if (foundIndex == -1) {
            throw new RuntimeException("No entry with username: " + username);
        }
        return foundIndex;
    }

    /**
     * Add the user's time to the list.
     * If the name is already in the last just sum the new time with existing time.
     * If the user is not already in the list then add their username and time to the list at their ranking (Sorted).
     *
     * @param username The user's name
     * @param userTime The time the user scored.
     */
    public void addUserTime(String username, Double userTime, String reason) {

        // Handle null cases
        if (username == null) {
            throw new NullPointerException();
        }
        if (userTime == null) {
            throw new NullPointerException();
        }

        //Check if the user is not already in the leaderboard
        for (int i = 0; i < listSize; i++) {
            if (placements.get(i).username.equals(username)) {
                placements.get(i).time += userTime;
                placements.get(i).reason = reason;
                return;
            }
        }
        for (int i = 0; i < listSize; i++) {
            if (placements.get(i).time > userTime) {
                placements.add(i, new BoardPlacement(username, userTime, reason));
                listSize++;
                return;
            }
        }
        placements.add(new BoardPlacement(username, userTime, reason));
        listSize++;
    }

    /**
     * Calculate a user's placing in a race for their username
     *
     * @param username The user of the player we want to check
     * @return The placing as an integer. Lower is a better placing.
     * @throws RuntimeException When the username is not in the list.
     */
    public int calculatePlacing(String username) throws RuntimeException {
        for (int i = 0; i < listSize; i++) {
            if (placements.get(i).username.equals(username)) {
                return i;
            }
        }
        throw new RuntimeException("No entry with username: " + username);
    }

    public List<String> getPlacings() {
        List<String> displayedPlacements = new ArrayList<>();
        for (int i = 0; i < listSize; i++) {
            double time = placements.get(i).time;
            if (time >= 9999) {
                displayedPlacements.add(getUsername(i) + ": DNF " + placements.get(i).reason);
            } else {
                displayedPlacements.add(getUsername(i) + ": " + time + placements.get(i).reason);
            }
        }
        return displayedPlacements;
    }

    /**
     * Check if this leaderboard is equal to another leaderboard
     *
     * @param otherLeaderboard The leaderboard to compare equality with.
     */
    public boolean equals(Leaderboard otherLeaderboard) {
        if (placements.size() != otherLeaderboard.size()) {
            return false;
        }
        for (int i = 0; i < listSize; i++) {
            if (!(placements.get(i).equals(otherLeaderboard.placements.get(i)))) {
                return false;
            }
        }
        return true;
    }


    /**
     * Inner class for storing the placemenet information
     */
    public class BoardPlacement {
        String username;
        Double time;
        String reason;

        BoardPlacement(String username, Double time, String reason) {
            this.username = username;
            this.time = time;
            this.reason = reason;
        }

        /**
         * Check if this board placement has the same time and username as another board placement.
         *
         * @param other The other BoardPlacement object.
         * @return True if they have equal attributes. False if at least one of the attributes are different.
         */
        public boolean equals(BoardPlacement other) {
            return (this.username.equals(other.username) && Objects.equals(this.time, other.time)
                    && Objects.equals(this.reason, other.reason));
        }
    }
}
