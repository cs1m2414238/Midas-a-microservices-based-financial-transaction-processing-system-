package com.jpmc.midascore;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jpmc.midascore.foundation.Transaction;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${general.kafka-topic}")
    private String topic;

    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(String transactionLine) {
        try {
            // Split the CSV line into parts
            String[] transactionData = transactionLine.split(",\\s*");

            // Build Transaction object
            Transaction transaction = new Transaction(
                    Long.parseLong(transactionData[0]),
                    Long.parseLong(transactionData[1]),
                    Float.parseFloat(transactionData[2])
            );

            // Convert Transaction object to JSON
            String json = objectMapper.writeValueAsString(transaction);

            // Send JSON string to Kafka
            kafkaTemplate.send(topic, json);
            System.out.println(" Sent to Kafka: " + json);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
