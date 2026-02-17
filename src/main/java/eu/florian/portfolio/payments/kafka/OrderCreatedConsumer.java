package eu.florian.portfolio.payments.kafka;

import eu.florian.portfolio.contracts.order.OrderCreatedEvent;
import eu.florian.portfolio.payments.domain.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.util.UUID;

@Component
public class OrderCreatedConsumer {

    private final ObjectMapper objectMapper;
    private final PaymentRepository paymentRepository;

    @Value("${app.kafka.topics.orderCreated}")
    private String topic;

    public OrderCreatedConsumer(ObjectMapper objectMapper, PaymentRepository paymentRepository) {
        this.objectMapper = objectMapper;
        this.paymentRepository = paymentRepository;
    }

    @KafkaListener(topics = "${app.kafka.topics.orderCreated}")
    public void onMessage(byte[] payload) throws Exception {
        OrderCreatedEvent event = objectMapper.readValue(payload, OrderCreatedEvent.class);

        PaymentEntity payment = new PaymentEntity(
                UUID.randomUUID(),
                event.orderId(),
                event.amount(),
                event.currency(),
                PaymentStatus.RECEIVED,
                Instant.now()
        );

        paymentRepository.save(payment);
    }
}