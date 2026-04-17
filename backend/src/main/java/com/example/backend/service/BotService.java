package com.example.backend.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.backend.model.BotReply;

@Service
public class BotService {
    private static final Logger logger = LoggerFactory.getLogger(BotService.class);
    public BotReply processMessage(String sender, String message) {
        logger.info("Incoming message | sender: {} | message: {}", sender, message);
        String reply = generateReply(message);
        logger.info("Sending reply: {}", reply);
        String status = reply.startsWith("I don't") ? "unrecognized" : "success";
        return new BotReply(reply, status);
    }
 
    private String generateReply(String message) {
        if (message == null || message.isBlank()) {
            return "I don't understand empty messages.";
        }
        String normalized = message.trim().toLowerCase();
        return switch (normalized) {
            case "hi", "hello", "hey"   -> "Hello! How can I help you today?";
            case "bye", "goodbye", "cya"-> "Goodbye! Have a great day!";
            case "help"                  -> "Available commands: hi, bye, help, thanks";
            case "thanks", "thank you"  -> "You're welcome!";
            default                      -> "I don't understand '" + message + "'. Try: hi, bye, help";
        };
    }
}