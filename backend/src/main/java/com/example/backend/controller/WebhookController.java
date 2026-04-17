package com.example.backend.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.model.BotReply;
import com.example.backend.model.WhatsAppMessage;
import com.example.backend.service.BotService;


@RestController
@RequestMapping("/webhook")
public class WebhookController {
    private final BotService botService;
 
    public WebhookController(BotService botService) {
        this.botService = botService;
    }
 
    @PostMapping
    public ResponseEntity<BotReply> receiveMessage(@RequestBody WhatsAppMessage incomingMessage) {

        if (incomingMessage.getSender() == null || incomingMessage.getMessage() == null) {
            return ResponseEntity
                    .badRequest()
                    .body(new BotReply("Missing 'sender' or 'message' field", "error"));
        }
        BotReply reply = botService.processMessage(
                incomingMessage.getSender(),
                incomingMessage.getMessage()
        );
 
        return ResponseEntity.ok(reply); 
    }
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("WhatsApp Bot is running!");
    }
    @GetMapping("/echo/{text}")
    public ResponseEntity<String> echo(@PathVariable String text) {
        return ResponseEntity.ok("Echo: " + text);
    }
}
