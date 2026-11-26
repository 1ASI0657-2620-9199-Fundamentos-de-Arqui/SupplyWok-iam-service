package aurora.supply_wok.platform.shared.infrastructure.messaging;

import aurora.supply_wok.platform.profiles.interfaces.events.SupplierProfileSyncRequestedIntegrationEvent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class IntegrationEventRabbitPublisherTests {

    @Mock
    private EventOutbox outbox;

    @InjectMocks
    private IntegrationEventRabbitPublisher publisher;

    @Test
    void handle_whenEventReceived_enqueuesWithSupplierRoutingKey() {
        // Arrange
        var event = new SupplierProfileSyncRequestedIntegrationEvent(
                "Proveedor Wok", "Juan Perez", "juan@proveedor.pe", "+51988888"
        );

        // Act
        publisher.handle(event);

        // Assert
        verify(outbox).enqueue(IntegrationEventRabbitPublisher.SUPPLIER_PROFILE_SYNC_ROUTING_KEY, event);
    }
}
