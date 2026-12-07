package io.github.tomaszfranczak.scoreboard;

import io.github.tomaszfranczak.scoreboard.internal.LiveScoreboard;
import io.github.tomaszfranczak.scoreboard.model.Match;
import io.github.tomaszfranczak.scoreboard.model.MatchId;

import java.util.List;

public interface Scoreboard {

    static Scoreboard create() {
        return new LiveScoreboard();
    }

    MatchId startMatch(String homeTeam, String awayTeam);

    void updateScore(MatchId matchId, int homeScore, int awayScore);

    boolean updateScore(MatchId matchId, int homeScore, int awayScore, long sequenceNumber);

    void finishMatch(MatchId matchId);

    List<Match> getSummary();

    int getGoalsScoredBy(String team);
}
