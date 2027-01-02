package com.streaming.simulation_service.registry;

import com.streaming.library.enums.Sport;
import com.streaming.simulation_service.simulators.Simulator;
import com.streaming.simulation_service.simulators.soccer.SoccerSimulator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

/**
 * Unit tests for the {@link SimulatorRegistry} class.
 *
 * @see SimulatorRegistry
 */
@ExtendWith(MockitoExtension.class)
public class SimulatorRegistryTest {

    @Mock
    SoccerSimulator soccerSimulator;

    SimulatorRegistry simulatorRegistry;

    @BeforeEach
    public void setUp() {
        simulatorRegistry = new SimulatorRegistry(getSimulators());
    }

    /**
     * Set up the list of {@link Simulator}'s to return for the {@link SimulatorRegistry}.
     *
     * @return a {@link List} of {@link Simulator} objects.
     */
    private List<Simulator> getSimulators() {
        when(soccerSimulator.getSport()).thenReturn(Sport.SOCCER);

        return List.of(soccerSimulator);
    }

    /**
     * Test the {@link SimulatorRegistry#getSimulator(Sport)} method.
     */
    @Test
    public void testGetSimulator() {
        Simulator simulator = simulatorRegistry.getSimulator(Sport.SOCCER);

        assertNotNull(simulator);
        assertSame(soccerSimulator, simulator);
    }

    /**
     * Test the {@link SimulatorRegistry#getSimulator(Sport)} method with an invalid argument.
     * Validate it throws an exception.
     */
    @Test
    public void testGetSimulatorThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> simulatorRegistry.getSimulator(null));
    }
}
