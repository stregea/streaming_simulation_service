package com.streaming.simulation_service.registry;

import com.streaming.library.enums.Sport;
import com.streaming.simulation_service.factory.matchprogress.MatchProgressFactory;
import com.streaming.simulation_service.factory.team.TeamFactory;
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
 * Unit tests for the {@link TeamFactoryRegistry} class.
 *
 * @see TeamFactoryRegistry
 */
@ExtendWith(MockitoExtension.class)
public class TeamFactoryRegistryTest {

    @Mock
    private TeamFactory teamFactory;

    TeamFactoryRegistry teamFactoryRegistry;

    @BeforeEach
    public void setUp() {
        teamFactoryRegistry = new TeamFactoryRegistry(getFactories());
    }

    /**
     * Set up the list of {@link TeamFactory}'s to return for the {@link TeamFactoryRegistry}.
     *
     * @return a {@link List} of {@link TeamFactory} objects.
     */
    private List<TeamFactory> getFactories() {
        when(teamFactory.getSport()).thenReturn(Sport.SOCCER);

        return List.of(teamFactory);
    }

    /**
     * Test the {@link TeamFactoryRegistry#getTeamFactory(Sport)} method.
     */
    @Test
    public void testGetTeamFactory() {
        TeamFactory factory = teamFactoryRegistry.getTeamFactory(Sport.SOCCER);

        assertNotNull(factory);
        assertSame(teamFactory, factory);
    }

    /**
     * Test the {@link TeamFactoryRegistry#getTeamFactory(Sport)} method with an invalid argument.
     * Validate it throws an exception.
     */
    @Test
    public void testGetTeamFactoryThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> teamFactoryRegistry.getTeamFactory(null));
    }
}
