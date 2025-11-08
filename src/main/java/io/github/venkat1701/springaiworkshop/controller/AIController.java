package io.github.venkat1701.springaiworkshop.controller;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ask")
public class AIController {

    private final ChatClient chatClient;

    public AIController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping
    public String ask(@RequestBody Map<String, String> request) {
        String message = request.get("message");
        return chatClient.prompt(message)
            .call()
            .content();
    }
}