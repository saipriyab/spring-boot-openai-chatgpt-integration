package com.example.spring_boot_chatbot.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AIController {
	
	private final ChatClient chatClient;

    // Spring Boot provides ChatClient.Builder automatically if a ChatModel is present
    public AIController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }
	
	@GetMapping("/read")
	public String prompt(@RequestParam String message)
	{
		return chatClient.prompt().user(message).call().content();
	}

}
