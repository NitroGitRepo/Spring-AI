package com.learning.controller;

import com.learning.service.OpenAIChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/openai/api")
public class OpenAIChatController {
//    private final OpenAIChatService openAIChatService;
//
//    public OpenAIChatController(OpenAIChatService openAIChatService) {
//        this.openAIChatService = openAIChatService;
//    }
//
//    @GetMapping("/chat")
//    public String chat(String message){
//      String message_response =  openAIChatService.chatWithOpenAi(message);
//        System.out.println("Message from OpenAI: " + message_response);
//        return message_response;
//    }
}
