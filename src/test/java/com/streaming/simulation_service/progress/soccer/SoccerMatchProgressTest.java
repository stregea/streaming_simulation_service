package com.streaming.simulation_service.progress.soccer;

import com.streaming.library.enums.Sport;
import com.streaming.library.model.record.event.MatchEvent;
import com.streaming.simulation_service.state.SimulationMatchState;
import com.streaming.simulation_service.util.ClassTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Unit tests for the {@link SoccerMatchProgress} class.
 *
 * @see SoccerMatchProgress
 */
@ExtendWith(MockitoExtension.class)
public class SoccerMatchProgressTest implements ClassTest {

    SoccerMatchProgress soccerMatchProgress;

    @BeforeEach
    @Override
    public void setUp() {
        soccerMatchProgress = new SoccerMatchProgress(Instant.now());
    }

    /**
     * Test the {@link SoccerMatchProgress#getSport()} method.
     */
    @Test
    public void testGetSport() {
        assertEquals(Sport.SOCCER, soccerMatchProgress.getSport());
    }

    /**
     * Test the {@link SoccerMatchProgress#advance(MatchEvent)} method and validate
     * it throws a {@link IllegalArgumentException} when given an invalid {@link Instant} value.
     */
    @Test
    public void testAdvanceWithError() {
        MatchEvent matchEvent = mock(MatchEvent.class);

        // Have it return an invalid Instant to throw an error.
        when(matchEvent.timestamp()).thenReturn(Instant.now().minus(1, ChronoUnit.DAYS));

        assertThrows(IllegalArgumentException.class, () -> soccerMatchProgress.advance(matchEvent));
    }

    /**
     * Test the {@link SoccerMatchProgress#hasExpired()} method.
     */
    @Test
    public void testHasExpired() {
        MatchEvent matchEvent = mock(MatchEvent.class);

        when(matchEvent.timestamp()).thenReturn(Instant.now());
        soccerMatchProgress.advance(matchEvent);

        assertFalse(soccerMatchProgress.hasExpired());
    }
}
