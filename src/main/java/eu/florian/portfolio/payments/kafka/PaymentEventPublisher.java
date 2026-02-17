package eu.florian.portfolio.payments.kafka;

import eu.florian.portfolio.contracts.PaymentProcessedEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class PaymentEventPublisher {

    private final KafkaTemplate<String, byte[]> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @Value("${app.kafka.topics.paymentProcessed}")
    private String topic;

    public PaymentEventPublisher(KafkaTemplate<String, byte[]> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void publish(PaymentProcessedEvent event) {
        try {
            byte[] payload = objectMapper.writeValueAsBytes(event);
            kafkaTemplate.send(topic, event.orderId().toString(), payload);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to publish PaymentProcessedEvent", e);
        }
    }
}