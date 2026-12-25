package com.streaming.simulation_service.state;

import com.streaming.library.model.Score;
import com.streaming.library.model.record.Match;
import com.streaming.library.model.record.Team;
import com.streaming.library.model.record.event.MatchEvent;
import com.streaming.simulation_service.progress.MatchProgress;
import com.streaming.simulation_service.util.ClassTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for the {@link SimulationMatchState} class.
 *
 * @see SimulationMatchState
 */
@ExtendWith(MockitoExtension.class)
public class SimulationMatchStateTest implements ClassTest {

    public SimulationMatchState matchState;

    @BeforeEach
    @Override
    public void setUp() {
        matchState = new SimulationMatchState();
    }

    /**
     * Test the {@link SimulationMatchState#getMatch()} method.
     */
    @Test
    public void testGetMatch() {
        Match match = mock(Match.class);
        matchState.setMatch(match);

        assertEquals(match, matchState.getMatch());
    }

    /**
     * Test the {@link SimulationMatchState#getActingTeam()} method.
     */
    @Test
    public void testGetActingTeam() {
        Team team = mock(Team.class);
        matchState.setActingTeam(team);

        assertEquals(team, matchState.getActingTeam());
    }

    /**
     * Test the {@link SimulationMatchState#getMatchProgress()} method.
     */
    @Test
    public void testMatchProgress() {
        MatchProgress matchProgress = mock(MatchProgress.class);
        matchState.setMatchProgress(matchProgress);

        assertEquals(matchProgress, matchState.getMatchProgress());
    }

    /**
     * Test the {@link SimulationMatchState#isMatchOver()} method.
     */
    @Test
    public void testIsMatchOver() {
        MatchProgress matchProgress = mock(MatchProgress.class);
        matchState.setMatchProgress(matchProgress);

        when(matchProgress.hasExpired()).thenReturn(false);

        assertFalse(matchState.isMatchOver());
    }

    /**
     * Test the {@link SimulationMatchState#advanceClock(MatchEvent)} method.
     */
    @Test
    public void testAdvanceClock() {
        MatchEvent matchEvent = mock(MatchEvent.class);
        MatchProgress matchProgress = mock(MatchProgress.class);

        matchState.setMatchProgress(matchProgress);

        matchState.advanceClock(matchEvent);

        verify(matchProgress, times(1)).advance(matchEvent);
    }

    /**
     * Test the {@link SimulationMatchState#getScore()} method.
     */
    @Test
    public void testGetScore() {
        Score score = mock(Score.class);
        matchState.setScore(score);

        assertEquals(score, matchState.getScore());
    }

    /**
     * Test the {@link SimulationMatchState#getLastEventTimestamp()} method.
     */
    @Test
    public void testGetLastEventTimestamp() {
        Instant lastEventTimestamp = mock(Instant.class);
        matchState.setLastEventTimestamp(lastEventTimestamp);

        assertEquals(lastEventTimestamp, matchState.getLastEventTimestamp());
    }
}
