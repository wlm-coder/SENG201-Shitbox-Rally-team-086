package seng201.team0.race;

import java.util.ArrayList;
import java.util.List;

public class Leaderboard {
    private static ArrayList<String> names;
    private static ArrayList<Double> times;
    private int listSize;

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
     * Create a leaderboard from an array list of other leaderboards
     * where the times for eachn of the users is the sum of their times in the other races.
     * Order of data does not matter but the user should be in all races.
     * @param leaderboards the leaderboards to sum
     */
    public Leaderboard(ArrayList<Leaderboard> leaderboards){
        this.times = new ArrayList<Double>();
        this.names = new ArrayList<String>();
        this.listSize = leaderboards.getFirst().size();

        // Add each user to the list
        for (int i =1; i < this.listSize; i++){
            String userUsername = leaderboards.getFirst().getUsername(i);
            this.addUserTime(userUsername,0d);
        }
        // For each user in the list, add their time.
        for (int i =1; i < this.listSize; i++){
            String userUsername = this.getUsername(i);
            for(Leaderboard leaderboard: leaderboards) {
                this.addUserTime(userUsername,leaderboard.getTime(userUsername));
            }
        }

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

    /**
     * Get the index where a username is stored in the leaderboard
     * @param username The username to be checked
     * @return the index as an integer
     */
    public int getIndexOfUsername(String username) {
        return this.names.indexOf(username);
    }

    /**
     * Add the user's time to the list.
     * If the name is already in the last just sum the new time with existing time.
     * If the user is not already in the list then add them to the list along with their time.
     * @param username The user's name
     * @param userTime The time the user scored.
     */
    public void addUserTime(String username, double userTime){
        //Check if the user is not already in the leaderboard
        if (!names.contains(username)){
            names.add(username);
            times.add(userTime);
            listSize++;
        } else {
            int userEntryIndex = names.indexOf(username);
            times.set(userEntryIndex, times.get(userEntryIndex) + userTime);
        }
    }

    /**
     * Calculate a user's placing in a race for their username
     * @param username The user of the player we want to check
     * @return The placing as an integer. Lower is a better placing.
     */
    public int calculatePlacing(String username) {
        int placement = size();
        double myTime = getTime(username);
        for (double time: times) {
            if (myTime <= time) {
                placement -= 1;
            }
        }
        return placement;
    }
    public List<String> getPlacings() {
        List<String> placings = new ArrayList<>();
        for (int i = 0; i < this.listSize; i++) {
            if (times.get(i)>999){
                placings.add(names.get(i) + " - DNF");
            }
            else{placings.add(names.get(i) + " - " + times.get(i));}
        }
        return placings;


    }
}
