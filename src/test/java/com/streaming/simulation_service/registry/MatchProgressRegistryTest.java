package com.streaming.simulation_service.registry;

import com.streaming.library.enums.Sport;
import com.streaming.simulation_service.factory.matchprogress.MatchProgressFactory;
import com.streaming.simulation_service.factory.matchprogress.soccer.SoccerMatchProgressFactory;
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
 * Unit tests for the {@link MatchProgressRegistry} class.
 *
 * @see MatchProgressRegistry
 */
@ExtendWith(MockitoExtension.class)
public class MatchProgressRegistryTest {

    @Mock
    private SoccerMatchProgressFactory soccerMatchProgressFactory;

    MatchProgressRegistry matchProgressRegistry;

    @BeforeEach
    public void setUp() {
        matchProgressRegistry = new MatchProgressRegistry(getFactories());
    }

    /**
     * Set up the list of {@link MatchProgressFactory}'s to return for the {@link MatchProgressRegistry}.
     *
     * @return a {@link List} of {@link MatchProgressFactory} objects.
     */
    private List<MatchProgressFactory> getFactories() {
        when(soccerMatchProgressFactory.getSport()).thenReturn(Sport.SOCCER);

        return List.of(soccerMatchProgressFactory);
    }

    /**
     * Test the {@link MatchProgressRegistry#getMatchProgressFactory(Sport)} method.
     */
    @Test
    public void testGetMatchProgressFactory() {
        MatchProgressFactory matchProgressFactory = matchProgressRegistry.getMatchProgressFactory(Sport.SOCCER);

        assertNotNull(matchProgressFactory);
        assertSame(soccerMatchProgressFactory, matchProgressFactory);
    }

    /**
     * Test the {@link MatchProgressRegistry#getMatchProgressFactory(Sport)} method with an invalid argument.
     * Validate it throws an exception.
     */
    @Test
    public void testGetMatchProgressFactoryThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> matchProgressRegistry.getMatchProgressFactory(null));
    }
}
