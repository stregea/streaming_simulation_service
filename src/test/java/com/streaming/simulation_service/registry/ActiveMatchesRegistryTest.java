package com.streaming.simulation_service.registry;

import com.streaming.library.model.record.Match;
import com.streaming.simulation_service.state.SimulationMatchState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;

/**
 * Unit tests for the {@link ActiveMatchesRegistry} class.
 *
 * @see ActiveMatchesRegistry
 */
@ExtendWith(MockitoExtension.class)
public class ActiveMatchesRegistryTest {
    @Mock
    SimulationMatchState simulationMatchState;

    UUID MATCH_ID = UUID.randomUUID();

    ActiveMatchesRegistry activeMatchesRegistry;

    @BeforeEach
    public void setUp() {
        lenient().when(simulationMatchState.getMatch()).thenReturn(mock(Match.class));
        lenient().when(simulationMatchState.getMatch().id()).thenReturn(MATCH_ID);

        activeMatchesRegistry = new ActiveMatchesRegistry();
    }

    /**
     * Test the {@link ActiveMatchesRegistry#addMatch(SimulationMatchState)} method.
     */
    @Test
    public void testAddMatch() {
        activeMatchesRegistry.addMatch(simulationMatchState);

        assertEquals(1, activeMatchesRegistry.getActiveMatches().size());
    }

    /**
     * Test the {@link ActiveMatchesRegistry#removeMatch(SimulationMatchState)} method.
     */
    @Test
    public void testRemoveMatch() {
        activeMatchesRegistry.addMatch(simulationMatchState);

        // Test Remove Match
        activeMatchesRegistry.removeMatch(simulationMatchState);

        assertEquals(0, activeMatchesRegistry.getActiveMatches().size());
    }

    /**
     * Test the {@link ActiveMatchesRegistry#getActiveMatches()} method.
     */
    @Test
    public void testGetActiveMatches() {
        assertEquals(0, activeMatchesRegistry.getActiveMatches().size());
    }

    /**
     * Test the {@link ActiveMatchesRegistry#getMatch(UUID)} method.
     */
    @Test
    public void testGetMatch() {
        activeMatchesRegistry.addMatch(simulationMatchState);

        Optional<SimulationMatchState> match = activeMatchesRegistry.getMatch(MATCH_ID);

        assertNotNull(match);
    }

    /**
     * Test the {@link ActiveMatchesRegistry#getRandomMatch()} method.
     */
    @Test
    public void testGetRandomMatch() {
        activeMatchesRegistry.addMatch(simulationMatchState);

        Optional<SimulationMatchState> match = activeMatchesRegistry.getRandomMatch();

        assertNotNull(match);
    }

    /**
     * Test the {@link ActiveMatchesRegistry#getRandomMatch()} method and validate
     * an empty {@link Optional} object is returned.
     */
    @Test
    public void testGetRandomMatchReturnEmpty() {
        Optional<SimulationMatchState> match = activeMatchesRegistry.getRandomMatch();

        assertTrue(match.isEmpty());
    }
}
