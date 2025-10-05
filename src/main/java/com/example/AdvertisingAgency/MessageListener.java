package com.example.AdvertisingAgency;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class MessageListener {

    private static final Logger log = LoggerFactory.getLogger(MessageListener.class);

    @RabbitListener(queues = "${queue.name}")
    public void receiveMessage(String messageJson) {
        ObjectMapper mapper = new ObjectMapper();

        try {
            Map<String, Object> data = mapper.readValue(messageJson, new TypeReference<>() {});
            String description = (String) data.get("description");
            String createdAt = data.get("createdAt").toString();
            String user = (String) data.get("user");

            // Using logger instead of System.out for better practice
            log.info("New post for advertising: ");
            log.info("Description: {}", description);
            log.info("Created At: {}", createdAt);
            log.info("User: {}", user);

        } catch (Exception e) {
            log.error("Failed to process message: {}", messageJson);
        }
    }
}