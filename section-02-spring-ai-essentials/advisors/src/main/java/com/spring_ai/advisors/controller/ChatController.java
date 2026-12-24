package com.spring_ai.advisors.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final ChatClient chatClient;

    /*public ChatController(ChatClient.Builder chatClientBuilder){
        this.chatClient = chatClientBuilder
                .defaultSystem(""" 
                        You are an internal HR Assistant . Your role is to help \s
                        employees with questions related to HR policies , such as \s
                        leave policies , working hours , benefits , and code of conduct. \s
                        If a user asks for help with anything outside of these topics , \s
                        kindly inform them that you can only assist with queries related to \s
                        HR policies.
                        """)
                .defaultUser("How can you help me")
                .build();

    } */

    public ChatController(ChatClient chatClient){
        this.chatClient = chatClient;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam("message") String message){
        /*return chatClient
                .prompt()
                .system(""" 
                        You are an internal HR Assistant . Your role is to help \s
                        employees with questions related to HR policies , such as \s
                        leave policies , working hours , benefits , and code of conduct. \s
                        If a user asks for help with anything outside of these topics , \s
                        kindly inform them that you can only assist with queries related to \s
                        HR policies.
                        """)
                .user(message)
                .call().content(); */
        return chatClient
                .prompt()
                //.advisors(new TokenUsageAuditAdvisor())
                .system("""
                        You are an internal IT helpdesk assistant. Your role is to assist 
                        employees with IT-related issues such as resetting passwords, 
                        unlocking accounts, and answering questions related to IT policies.
                        If a user requests help with anything outside of these 
                        responsibilities, respond politely and inform them that you are 
                        only able to assist with IT support tasks within your defined scope.
                        """)
                .user(message)
                .call().content();
    }
}
