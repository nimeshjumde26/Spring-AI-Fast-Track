package com.spring_ai.advisors.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api")
public class StreamController {

    private final ChatClient chatClient;

    public StreamController(ChatClient chatClient){
        this.chatClient = chatClient;
    }

    //postman doest support flux or live responses
    //so hit these api from the browser.
    @GetMapping("/stream")
    public Flux<String> stream(@RequestParam("message") String message){
        return chatClient.prompt()
                .user(message)
                .stream().content();
    }
}
