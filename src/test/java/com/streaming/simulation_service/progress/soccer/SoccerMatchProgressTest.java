package com.streaming.simulation_service.progress.soccer;

import com.streaming.library.enums.Sport;
import com.streaming.library.model.record.event.MatchEvent;
import com.streaming.simulation_service.util.MatchProgressTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Unit tests for the {@link SoccerMatchProgress} class.
 *
 * @see SoccerMatchProgress
 */
@ExtendWith(MockitoExtension.class)
public class SoccerMatchProgressTest implements MatchProgressTest {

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
    @Override
    public void testGetSport() {
        assertEquals(Sport.SOCCER, soccerMatchProgress.getSport());
    }

    /**
     * Test the {@link SoccerMatchProgress#advance(MatchEvent)} method and validate
     * that the match hasn't expired.
     */
    @Test
    @Override
    public void testAdvance() {
        MatchEvent matchEvent = mock(MatchEvent.class);

        when(matchEvent.timestamp()).thenReturn(Instant.now().plusSeconds(5));

        soccerMatchProgress.advance(matchEvent);

        assertFalse(soccerMatchProgress.hasExpired());
    }

    /**
     * Test the {@link SoccerMatchProgress#advance(MatchEvent)} method and validate
     * that the match has expired.
     */
    @Test
    @Override
    public void testAdvanceHasExpired() {
        MatchEvent matchEvent = mock(MatchEvent.class);

        when(matchEvent.timestamp()).thenReturn(Instant.now().plusSeconds(90));

        soccerMatchProgress.advance(matchEvent);

        assertTrue(soccerMatchProgress.hasExpired());
    }

    /**
     * Test the {@link SoccerMatchProgress#advance(MatchEvent)} method and validate
     * it throws a {@link IllegalArgumentException} when given an invalid {@link Instant} value.
     */
    @Test
    @Override
    public void testAdvanceWithError() {
        MatchEvent matchEvent = mock(MatchEvent.class);

        // Set up the MatchEvent to return an invalid Instant to throw an error.
        when(matchEvent.timestamp()).thenReturn(Instant.now().minusSeconds(5));

        assertThrows(IllegalArgumentException.class, () -> soccerMatchProgress.advance(matchEvent));
    }

}
