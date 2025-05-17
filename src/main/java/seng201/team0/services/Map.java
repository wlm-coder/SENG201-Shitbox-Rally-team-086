package seng201.team0.services;

import seng201.team0.race.Leaderboard;

import java.util.List;


public enum Map {
    NZForward,
    NZReversed,
    ItalyForward,
    ItalyReversed,
    JapanForward,
    JapanReversed;

    public double getDuration(){
        return switch (this){
            case NZForward -> 0.0;
        };
    }

    public List<Route> getRoutes(){
        return switch (this){
            case NZForward -> {}
        };
    }

    public int getNumberOfEntries(){
        return switch (this){
            case NZForward -> 6;
            case NZReversed -> 6;
            case ItalyForward -> 6;
            case ItalyReversed -> 6;
            case JapanForward -> 6;
            case JapanReversed -> 6;
        };
    }


    public double getMaxPrizeMoney(){
        return switch (this){
            case NZForward -> 1000d;
            case NZReversed -> 0.0;
            case ItalyForward -> 0.0;
            case ItalyReversed -> 0.0;
            case JapanForward -> 0.0;
            case JapanReversed -> 0.0;
        };
    }

    public Leaderboard getLeaderboard(){
        return switch (this) {
            case NZForward -> DataParserService.loadLeaderboard("nzForward");
            case NZReversed -> DataParserService.loadLeaderboard("nzReversed");
            case ItalyForward -> DataParserService.loadLeaderboard("italyForward");
            case ItalyReversed -> DataParserService.loadLeaderboard("italyReversed");
            case JapanForward -> DataParserService.loadLeaderboard("japanForward");
            case JapanReversed -> DataParserService.loadLeaderboard("japanReversed");
        };
    }

    public String getImageIconPath(){
        String folderPath = "src/main/resources/";
        return switch (this){
            case NZForward -> folderPath + "nzForward.png";
            case NZReversed -> folderPath + "nzReversed.png";
            case ItalyForward -> folderPath + "italyForward.png";
            case ItalyReversed -> folderPath + "italyReversed.png";
            case JapanForward -> folderPath + "japanForward.png";
            case JapanReversed -> folderPath + "japanReversed.png";
        };
    }
}
