package seng201.team86.RaceSimulation;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class LeaderboardTests {

    /**
     * This tests the equality method to check if two leaderboard are the same.
     * And also by extension this tests the size() method as this is required to work.
     */
    @Test
    void EqualityTest() {
        ArrayList<String> alphaNames = new ArrayList<>(); // What we are testing against
        alphaNames.add("Sam");
        alphaNames.add("Yuri");
        alphaNames.add("John");
        ArrayList<String> betaNames = new ArrayList<>(); // beta will be equal
        betaNames.add("Sam");
        betaNames.add("Yuri");
        betaNames.add("John");
        ArrayList<String> gammaNames = new ArrayList<>(); // Gamma will be different by username
        gammaNames.add("Sam");
        gammaNames.add("LeImposter");
        gammaNames.add("John");
        ArrayList<String> deltaNames = new ArrayList<>(); // Delta will have a different time
        deltaNames.add("Sam");
        deltaNames.add("Yuri");
        deltaNames.add("John");
        ArrayList<String> epsilonNames = new ArrayList<>(); // Epsiolon will have a different amount of times.
        epsilonNames.add("Sam");
        epsilonNames.add("Yuri");
        epsilonNames.add("John");
        epsilonNames.add("LeImposter"); // 4 data entries as apposed to 3

        ArrayList<Double> alphaTimes = new ArrayList<Double>();
        alphaTimes.add(10.0);
        alphaTimes.add(15.0);
        alphaTimes.add(18.0);
        ArrayList<Double> betaTimes = new ArrayList<Double>(); // beta will be equal
        betaTimes.add(10.0);
        betaTimes.add(15.0);
        betaTimes.add(18.0);
        ArrayList<Double> gammaTimes = new ArrayList<>(); // gamma will have different names
        gammaTimes.add(10.0);
        gammaTimes.add(15.0);
        gammaTimes.add(18.0);
        ArrayList<Double> deltaTimes = new ArrayList<>(); // delta times will have a different time
        deltaTimes.add(10.0);
        deltaTimes.add(99.0);
        deltaTimes.add(18.0);
        ArrayList<Double> epsilonTimes = new ArrayList<>(); // different number of entires
        epsilonTimes.add(10.0);
        epsilonTimes.add(15.0);
        epsilonTimes.add(18.0);
        epsilonTimes.add(19.0);

        ArrayList<String> finishReasons = new ArrayList<>();
        finishReasons.add("Yap Yap");
        finishReasons.add("Yap Yap");
        finishReasons.add("Yap Yap");
        ArrayList<String> epsilonFinishReasons = new ArrayList<>();
        epsilonFinishReasons.add("Yap Yap");
        epsilonFinishReasons.add("Yap Yap");
        epsilonFinishReasons.add("Yap Yap");
        epsilonFinishReasons.add("Yap Yap");
        ArrayList<String> finishReasons2 = new ArrayList<>();
        finishReasons2.add("Brrr");
        finishReasons2.add("Brrr");
        finishReasons2.add("Brrr");

        Leaderboard alpha = new Leaderboard(alphaNames, alphaTimes, finishReasons);
        Leaderboard beta = new Leaderboard(betaNames, betaTimes, finishReasons);
        Leaderboard gamma = new Leaderboard(gammaNames, gammaTimes, finishReasons);
        Leaderboard delta = new Leaderboard(deltaNames, deltaTimes, finishReasons);
        Leaderboard epsilon = new Leaderboard(epsilonNames, epsilonTimes, epsilonFinishReasons);
        Leaderboard zeta = new Leaderboard(alphaNames, alphaTimes, finishReasons2);

        assertTrue(alpha.equals(alpha)); // Check against the exact same object
        assertTrue(alpha.equals(beta)); // Different object, same data
        assertFalse(alpha.equals(gamma)); // One different name
        assertFalse(alpha.equals(delta)); // One different time
        assertFalse(alpha.equals(epsilon)); // Different lengths.
        assertFalse(alpha.equals(zeta)); // Different finish reasons.
    }

    /**
     * Test if the size() method is functioning as expected.
     */
    @Test
    void sizeTest(){
        Leaderboard primaryBoard = new Leaderboard();
        assertEquals(0, primaryBoard.size());
        primaryBoard.addUserTime("Amanda", 10d, "");
        assertEquals(1, primaryBoard.size());
        primaryBoard.addUserTime("Beck", 15d, "");
        assertEquals(2, primaryBoard.size());
        primaryBoard.addUserTime("Cloe", 20d, "");
        assertEquals(3, primaryBoard.size());
    }

    /**
     * Test if adding a user with placing around the center works as expected.
     */
    @Test
    void addUserToSecondPlace(){
        Leaderboard primaryBoard = new Leaderboard();
        primaryBoard.addUserTime("Amanda", 10d, "");
        primaryBoard.addUserTime("Beck", 15d, "");
        primaryBoard.addUserTime("Cloe", 20d, "");
        assertEquals(3, primaryBoard.size());

        // Add someone in second place
        primaryBoard.addUserTime("Daniel", 12d, "");
        assertEquals(4, primaryBoard.size());
        assertEquals(1,primaryBoard.getIndexOfUsername("Daniel")); // Check that he was added in second place.
        assertEquals(2,primaryBoard.getIndexOfUsername("Beck")); // Check that existing second got bumped.
    }

    /**
     * Check if adding a user that has a time matching an already existing time functions as expected.
     */
    @Test
    void addUserWithOverlappingTime(){
        Leaderboard primaryBoard = new Leaderboard();
        primaryBoard.addUserTime("Amanda", 10d, "");
        primaryBoard.addUserTime("Beck", 15d, "");
        primaryBoard.addUserTime("Cloe", 20d, "");
        primaryBoard.addUserTime("Daniel", 15d, "");

        assertEquals(2, primaryBoard.getIndexOfUsername("Daniel")); // Should be
        assertEquals(1, primaryBoard.getIndexOfUsername("Beck")); // Should be same place
        assertEquals(3, primaryBoard.getIndexOfUsername("Cloe")); // Should be bumped back by one
    }

    /**
     * Check if the leaderboards are sorting their data as they add entries.
     */
    @Test
    void areLeaderboardsSorting(){
        Leaderboard primaryBoard = new Leaderboard();
        primaryBoard.addUserTime("Amanda", 10d, "");
        primaryBoard.addUserTime("Beck", 15d, "");
        primaryBoard.addUserTime("Cloe", 20d, "");
        primaryBoard.addUserTime("Daniel", 15d, "");

        Leaderboard secondaryBoard = new Leaderboard();
        secondaryBoard.addUserTime("Beck", 15d, "");
        // Daniel must always be after beck though because of shared time.
        secondaryBoard.addUserTime("Daniel", 15d, "");
        secondaryBoard.addUserTime("Cloe", 20d, "");
        secondaryBoard.addUserTime("Amanda", 10d, "");

        assertTrue(primaryBoard.equals(secondaryBoard));
    }

    @Test
    void addUserThatAlreadyExists(){
        Leaderboard primaryBoard = new Leaderboard();
        primaryBoard.addUserTime("Amanda", 10d, "");
        primaryBoard.addUserTime("Beck", 15d, "");
        primaryBoard.addUserTime("Cloe", 20d, "");
        primaryBoard.addUserTime("Daniel", 15d, "");

        primaryBoard.addUserTime("Beck", 10d, "");

        assertEquals(25d, primaryBoard.getTime("Beck"));
    }

    @Test
    void addNullUsername(){
        Leaderboard primaryBoard = new Leaderboard();
        primaryBoard.addUserTime("Amanda", 10d, "");
        primaryBoard.addUserTime("Beck", 15d, "");
        primaryBoard.addUserTime("Cloe", 20d, "");

        assertThrows(NullPointerException.class, () -> primaryBoard.addUserTime(null, 10d, ""));
    }
    @Test
    void addNullTime(){
        Leaderboard primaryBoard = new Leaderboard();
        primaryBoard.addUserTime("Amanda", 10d, "");
        primaryBoard.addUserTime("Beck", 15d, "");
        primaryBoard.addUserTime("Cloe", 20d, "");

        assertThrows(NullPointerException.class, () -> primaryBoard.addUserTime("Daniel", null, ""));
    }

}
