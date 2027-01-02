package com.streaming.simulation_service.simulators.soccer;

import com.streaming.library.enums.EventType;
import com.streaming.library.enums.Sport;
import com.streaming.library.model.Score;
import com.streaming.library.model.record.Match;
import com.streaming.library.model.record.Team;
import com.streaming.library.model.record.event.MatchEvent;
import com.streaming.simulation_service.simulators.Simulator;
import com.streaming.simulation_service.state.SimulationMatchState;
import com.streaming.simulation_service.util.SimulatorTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;

/**
 * Unit tests for the {@link SoccerSimulator} class.
 *
 * @see SoccerSimulator
 */
@ExtendWith(MockitoExtension.class)
public class SoccerSimulatorTest implements SimulatorTest {

    @Mock
    SimulationMatchState simulationMatchState;

    Simulator soccerSimulator;

    @BeforeEach
    @Override
    public void setUp() {
        soccerSimulator = new SoccerSimulator();
        setUpMatchState();
    }

    /**
     * Helper function to have the {@link SimulationMatchState} object set and ready for use within
     * the unit tests.
     */
    private void setUpMatchState() {
        Team homeTeam = mock(Team.class);
        Team awayTeam = mock(Team.class);
        Match match = mock(Match.class);
        Score score = mock(Score.class);

        lenient().when(homeTeam.name()).thenReturn("homeTeam");
        lenient().when(awayTeam.name()).thenReturn("awayTeam");
        lenient().when(match.homeTeam()).thenReturn(homeTeam);
        lenient().when(match.awayTeam()).thenReturn(awayTeam);
        lenient().when(match.id()).thenReturn(UUID.randomUUID());
        lenient().when(simulationMatchState.getMatch()).thenReturn(match);
        lenient().when(simulationMatchState.getActingTeam()).thenReturn(homeTeam);
        lenient().when(simulationMatchState.getScore()).thenReturn(score);
    }

    /**
     * Test the {@link SoccerSimulator#getSport()} method.
     */
    @Test
    @Override
    public void testGetSport() {
        assertEquals(Sport.SOCCER, soccerSimulator.getSport());
    }

    /**
     * Test the {@link SoccerSimulator#generateEvent(SimulationMatchState)} method.
     */
    @Test
    @Override
    public void testGenerateEvent() {
        // Having it run 10 times to handle the random nature of the event selection and make sure all line
        // are covered by the test.
        for (int i = 0; i < 25; i++) {
            MatchEvent event = soccerSimulator.generateEvent(simulationMatchState);

            assertNotNull(event);
            assertEquals(MatchEvent.class, event.getClass());
            assertNotNull(event.id());
            assertNotNull(event.matchId());
            assertNotNull(event.sport());
            assertNotNull(event.eventType());
            assertNotNull(event.timestamp());
            assertNotNull(event.payload());
        }
    }

    /**
     * Test the {@link SoccerSimulator#getEventTypes()} method.
     */
    @Test
    @Override
    public void testGetEventTypes() {
        List<EventType> expectedTypes = List.of(EventType.PASS, EventType.SHOT, EventType.GOAL, EventType.MISS, EventType.ASSIST);

        assertTrue(soccerSimulator.getEventTypes().containsAll(expectedTypes));
    }

    /**
     * Test the {@link SoccerSimulator#generatePayload(SimulationMatchState)} method.
     */
    @Test
    @Override
    public void testGeneratePayload() {
        // todo
        Map<String, Object> payload = soccerSimulator.generatePayload(simulationMatchState);

        assertNotNull(payload);
        assertTrue(payload.containsKey("team"));
        assertTrue(payload.containsKey("homeTeam"));
        assertTrue(payload.containsKey("awayTeam"));
    }
}
