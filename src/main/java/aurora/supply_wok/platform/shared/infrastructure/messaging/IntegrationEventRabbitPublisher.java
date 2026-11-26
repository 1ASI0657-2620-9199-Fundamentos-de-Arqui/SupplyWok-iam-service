package aurora.supply_wok.platform.shared.infrastructure.messaging;

import aurora.supply_wok.platform.profiles.interfaces.events.SupplierProfileSyncRequestedIntegrationEvent;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.context.event.EventListener;

@Component
@ConditionalOnProperty(name = "supplywok.messaging.enabled", havingValue = "true", matchIfMissing = true)
public class IntegrationEventRabbitPublisher {

    public static final String SUPPLIER_PROFILE_SYNC_ROUTING_KEY = "profiles.supplier.sync-requested";

    private final EventOutbox outbox;

    public IntegrationEventRabbitPublisher(EventOutbox outbox) {
        this.outbox = outbox;
    }

    @EventListener
    public void handle(SupplierProfileSyncRequestedIntegrationEvent event) {
        outbox.enqueue(SUPPLIER_PROFILE_SYNC_ROUTING_KEY, event);
    }
}
