package com.formacion.infraesructure.adapter.out.messaging.kafka;

import com.formacion.application.event.integration.NotificationReservaIntegrationEvent;
import com.formacion.application.event.integration.ReservaIntegrationEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificadorReservaKafka implements NotificationReservaIntegrationEvent {
	KafkaTemplate<String, ReservaIntegrationEvent> template;
	final String TOPIC_NAME="reservaTopic";
	public NotificadorReservaKafka(KafkaTemplate<String, ReservaIntegrationEvent> template) {
		this.template = template;
	}

	@Override
	public void handle(ReservaIntegrationEvent event) {
		template.send(TOPIC_NAME, event);
	}

}
