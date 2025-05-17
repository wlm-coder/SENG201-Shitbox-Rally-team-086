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

    public List<Route[]> getRoutes(){
        return switch (this){
            case ItalyForward -> List.of(new Route[]{Route.itaR1GR, Route.itaR1TR}, new Route[]{Route.itaR2GR, Route.itaR2TR}, new Route[]{Route.itaR3GR, Route.itaR3TR});
            case ItalyReversed -> List.of(new Route[]{Route.itaR1GRreversed, Route.itaR1TRreversed}, new Route[]{Route.itaR2GRreversed, Route.itaR2TRreversed}, new Route[]{Route.itaR3GRreversed, Route.itaR3TRreversed});
            case NZForward -> List.of(new Route[]{Route.nzR1GR, Route.nzR1GR2}, new Route[]{Route.nzR2DR2, Route.nzR2GR,Route.nzR2TR}, new Route[]{Route.nzR3GR, Route.nzR3TR,Route.nzR3TR});
            case NZReversed -> List.of(new Route[]{Route.nzR1GRreversed, Route.nzR1GR2reversed}, new Route[]{Route.nzR2DR2reversed, Route.nzR2GRreversed,Route.nzR2TRreversed}, new Route[]{Route.nzR3GRreversed, Route.nzR3TRreversed,Route.nzR3TRreversed});
            case JapanForward -> List.of(new Route[]{Route.jpR1DR, Route.jpR1GR,Route.jpR1TR}, new Route[]{Route.jpR2DR, Route.jpR2TR}, new Route[]{Route.jpR3DR, Route.jpR3TR});
            case JapanReversed -> List.of(new Route[]{Route.jpR1DRreversed, Route.jpR1GRreversed,Route.jpR1TRreversed}, new Route[]{Route.jpR2DRreversed, Route.jpR2TRreversed}, new Route[]{Route.jpR3DRreversed, Route.jpR3TRreversed});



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
        String folderPath = "src/main/resources/ImageIcons/Maps";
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
