package com.streaming.simulation_service.util;

import com.streaming.simulation_service.simulators.Simulator;
import com.streaming.simulation_service.state.SimulationMatchState;

/**
 * Test contract for unit tests validating {@link Simulator} class types.
 *
 * <p>Implementing classes should provide a concrete test that verifies the
 * behavior of a specific class type.
 */
public interface SimulatorTest {
    /**
     * Set up the test environment before each test method is executed.
     */
    void setUp();

    /**
     * Test the {@link Simulator#getSport()} method.
     */
    void testGetSport();

    /**
     * Test the {@link Simulator#generateEvent(SimulationMatchState)} method.
     */
    void testGenerateEvent();

    /**
     * Test the {@link Simulator#getEventTypes()} method.
     */
    void testGetEventTypes();

    /**
     * Test the {@link Simulator#generatePayload(SimulationMatchState)} method.
     */
    void testGeneratePayload();
}
