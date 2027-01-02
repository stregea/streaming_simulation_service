package com.streaming.simulation_service.util;

import com.streaming.library.model.record.event.MatchEvent;
import com.streaming.simulation_service.progress.MatchProgress;

import java.time.Instant;

/**
 * Test contract for unit tests validating {@link MatchProgress} class types.
 *
 * <p>Implementing classes should provide a concrete test that verifies the
 * behavior of a specific class type.
 */
public interface MatchProgressTest {
    /**
     * Set up the test environment before each test method is executed.
     */
    void setUp();

    /**
     * Test the {@link MatchProgress#getSport()} method.
     */
    void testGetSport();

    /**
     * Test the {@link MatchProgress#advance(MatchEvent)} method and validate
     * that the match hasn't expired.
     */
    void testAdvance();

    /**
     * Test the {@link MatchProgress#advance(MatchEvent)} method and validate
     * that the match has expired.
     */
    void testAdvanceHasExpired();

    /**
     * Test the {@link MatchProgress#advance(MatchEvent)} method and validate
     * it throws a {@link IllegalArgumentException} when given an invalid {@link Instant} value.
     */
    void testAdvanceWithError();
}
