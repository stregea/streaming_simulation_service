package com.streaming.simulation_service.kafka.producer;

import com.streaming.library.model.record.event.MatchEvent;
import com.streaming.simulation_service.util.ClassTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import java.util.UUID;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

/**
 * Unit tests for the {@link MatchEventProducer} class.
 *
 * @see MatchEventProducer
 */
@ExtendWith(MockitoExtension.class)
public class MatchEventProducerTest implements ClassTest {

    /**
     * Mocked {@link KafkaTemplate} object.
     */
    @Mock
    KafkaTemplate<String, MatchEvent> kafkaTemplate;

    /**
     * The {@link MatchEventProducer} instance under test.
     */
    MatchEventProducer matchEventProducer;

    /**
     * Set up the test environment before each test case.
     */
    @BeforeEach
    @Override
    public void setUp() {
        matchEventProducer = new MatchEventProducer(kafkaTemplate, "test_match_event_topic");
    }

    /**
     * Test the {@link MatchEventProducer#publishMatchEvent(MatchEvent)} method.
     */
    @Test
    public void testPublishMatchEvent() {
        MatchEvent match = mock(MatchEvent.class);

        when(match.matchId()).thenReturn(UUID.randomUUID());

        matchEventProducer.publishMatchEvent(match);

        InOrder inOrder = Mockito.inOrder(kafkaTemplate);

        // Verify that the Kafka template's send method was called with the correct parameters.
        inOrder.verify(kafkaTemplate).send("test_match_event_topic", match.matchId().toString(), match);
    }

    /**
     * Test the {@link MatchEventProducer#publishMatchEvent(MatchEvent)} method with a null match event.
     * This test ensures that no interactions with the Kafka template occur when a null match event is provided.
     */
    @Test
    public void testPublishNullMatchEvent() {
        matchEventProducer.publishMatchEvent(null);

        verifyNoMoreInteractions(kafkaTemplate);
    }
}
