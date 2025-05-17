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
            case NZReversed -> 0.0;
            case ItalyForward -> 0.0;
            case ItalyReversed -> 0.0;
            case JapanForward -> 0.0;
            case JapanReversed -> 0.0;
        };
    }
    public String getName(){
        return switch (this){
            case NZForward -> "NZ Forward";

            case NZReversed -> "NZ Reversed";
            case ItalyForward -> "Italy Forward";
            case ItalyReversed -> "Italy Reversed";
            case JapanForward -> "Japan Forward";
            case JapanReversed -> "Japan Reversed";
        };
    }

    public List<List<Route>> getRoutes(){
        return switch (this){
            case ItalyForward -> List.of(List.of(Route.itaR1GR, Route.itaR1TR), List.of(Route.itaR2GR, Route.itaR2TR), List.of(Route.itaR3GR, Route.itaR3TR));
            case ItalyReversed -> List.of(List.of(Route.itaR1GRreversed, Route.itaR1TRreversed), List.of(Route.itaR2GRreversed, Route.itaR2TRreversed), List.of(Route.itaR3GRreversed, Route.itaR3TRreversed));
            case NZForward -> List.of(List.of(Route.nzR1GR, Route.nzR1GR2), List.of(Route.nzR2DR2, Route.nzR2GR,Route.nzR2TR), List.of(Route.nzR3GR, Route.nzR3TR,Route.nzR3TR));
            case NZReversed -> List.of(List.of(Route.nzR1GRreversed, Route.nzR1GR2reversed), List.of(Route.nzR2DR2reversed, Route.nzR2GRreversed,Route.nzR2TRreversed), List.of(Route.nzR3GRreversed, Route.nzR3TRreversed,Route.nzR3TRreversed));
            case JapanForward -> List.of(List.of(Route.jpR1DR, Route.jpR1GR,Route.jpR1TR), List.of(Route.jpR2DR, Route.jpR2TR), List.of(Route.jpR3DR, Route.jpR3TR));
            case JapanReversed -> List.of(List.of(Route.jpR1DRreversed, Route.jpR1GRreversed,Route.jpR1TRreversed), List.of(Route.jpR2DRreversed, Route.jpR2TRreversed), List.of(Route.jpR3DRreversed, Route.jpR3TRreversed));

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
        String folderPath = "/ImageIcons/Maps/";
        return switch (this){
            case NZForward, NZReversed -> folderPath + "nzRoute.png";
            case ItalyForward, ItalyReversed -> folderPath + "itaRoute.png";
            case JapanForward, JapanReversed -> folderPath + "jpRoute.png";
        };
    }
}
