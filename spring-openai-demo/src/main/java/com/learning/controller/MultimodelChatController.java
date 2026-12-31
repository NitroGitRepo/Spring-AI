package com.learning.controller;

import com.learning.service.MultiModelChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MultimodelChatController {

    private final MultiModelChatService multiModelChatService;

    public MultimodelChatController(MultiModelChatService multiModelChatService){
        this.multiModelChatService = multiModelChatService;
    }


    @GetMapping("/chat/multimodel/openai")
    public String chatWithOpenAi(String message){
        return multiModelChatService.chatWithOpenAi(message);
    }

    @GetMapping("/chat/multimodel/ollama")
    public String chatWithOllama(String message){
        return multiModelChatService.chatWithOllama(message);
    }

}
